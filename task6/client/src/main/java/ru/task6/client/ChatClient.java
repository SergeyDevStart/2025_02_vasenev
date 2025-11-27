package ru.task6.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.task6.common.JSONUtils;
import ru.task6.common.Message;
import ru.task6.common.MessageType;
import ru.task6.presenter.ChatClientEvents;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;


public class ChatClient {
    private static final Logger log = LogManager.getLogger(ChatClient.class);

    private final AtomicReference<ClientState> state = new AtomicReference<>(ClientState.DISCONNECTED);
    private final List<ChatClientEvents> listeners = new CopyOnWriteArrayList<>();
    private final Object sendLock = new Object();

    private Socket socket;
    private BufferedReader in;
    private BufferedWriter out;
    private Thread listenerThread;

    private String clientName;

    public void addListener(ChatClientEvents listener) {
        listeners.add(listener);
    }

    public void connect(String clientName, String host, int port) {
        if (!state.compareAndSet(ClientState.DISCONNECTED, ClientState.CONNECTING)) {
            return;
        }

        this.clientName = clientName;
        boolean connectSuccess = false;

        try {
            socket = new Socket(host, port);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));

            startListening();

            send(Message.builder()
                    .type(MessageType.CONNECT)
                    .userName(clientName)
                    .build()
            );

            connectSuccess = true;

        } catch (IOException e) {
            log.error("Failed to connect {}: {}", clientName, e.getMessage());
            notifyListeners(listener -> listener.onConnectionError("Failed to connect: " + e.getMessage()));
        } finally {
            if (!connectSuccess) {
                closeConnect();
            }
        }
    }

    public void sendMessageToChat(String text) {
        if (text == null || text.isBlank()) return;
        send(Message.builder()
                .type(MessageType.MESSAGE)
                .userName(clientName)
                .textMessage(text)
                .build()
        );
    }

    public void disconnect() {
        ClientState currentState = state.get();
        if (currentState == ClientState.DISCONNECTED || currentState == ClientState.DISCONNECTING) {
            return;
        }
        state.set(ClientState.DISCONNECTING);

        if (currentState == ClientState.CONNECTED) {
            send(Message.builder().type(MessageType.DISCONNECT).build());
        } else {
            closeConnect();
        }
    }

    private void startListening() {
        listenerThread = new Thread(() -> {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    Message message = JSONUtils.fromJson(line, Message.class);
                    handleMessage(message);
                }
            } catch (IOException e) {
                log.warn("Listener stopped: {}", e.getMessage());
                ClientState currentState = state.get();
                if (currentState == ClientState.CONNECTED || currentState == ClientState.CONNECTING) {
                    notifyListeners(listener -> listener.onConnectionError("Connection lost: " + e.getMessage()));
                }
            } finally {
                closeConnect();
            }
        });

        listenerThread.start();
    }

    private void handleMessage(Message message) {
        switch (message.getType()) {
            case SYSTEM_CONNECT_ACK -> {
                state.set(ClientState.CONNECTED);
                notifyListeners(listener -> listener.onConnected(clientName));
            }
            case SYSTEM_USER_LIST -> notifyListeners(listener ->
                    listener.onUserList(message.getUserNames())
            );
            case MESSAGE -> notifyListeners(listener ->
                    listener.onChatMessage(
                            message.getUserName(),
                            message.getText(),
                            message.getCreated()
                    ));
            case SYSTEM_MESSAGE -> notifyListeners(listener ->
                    listener.onSystemMessage(message.getText(), message.getCreated()));
            case SYSTEM_ERROR -> {
                notifyListeners(l -> l.onServerError(message.getText()));
                closeConnect();
            }
            case DISCONNECT -> closeConnect();
        }
    }

    private void send(Message message) {
        synchronized (sendLock) {
            if (out == null) {
                notifyListeners(l -> l.onConnectionError("Not connected to server."));
                return;
            }

            try {
                String json = JSONUtils.toJson(message);
                out.write(json);
                out.newLine();
                out.flush();
            } catch (IOException e) {
                log.error("Error sending message: {}", e.getMessage());
                closeConnect();
            }
        }
    }

    private void closeConnect() {
        ClientState prevState = state.getAndSet(ClientState.DISCONNECTED);

        if (prevState == ClientState.DISCONNECTED) {
            return;
        }

        closeResources();

        stopListenerThread();

        notifyListeners(ChatClientEvents::onDisconnected);
        log.info("Client {} disconnected.", clientName);
    }

    private void notifyListeners(Consumer<ChatClientEvents> consumer) {
        listeners.forEach(consumer);
    }

    private void closeResources() {
        try {
            if (in != null) {
                in.close();
            }
        } catch (IOException e) {
            log.error("Error closing input stream", e);
        }

        try {
            if (out != null) {
                out.close();
            }
        } catch (IOException e) {
            log.error("Error closing output stream", e);
        }

        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            log.error("Error closing socket", e);
        }
    }

    private void stopListenerThread() {
        if (listenerThread != null && listenerThread.isAlive()) {
            try {
                listenerThread.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
