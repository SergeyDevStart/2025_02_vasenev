package ru.task6.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.task6.common.JSONUtils;
import ru.task6.common.Message;
import ru.task6.gui.ChatClientEvents;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;


public class ChatClient {
    private static final Logger log = LogManager.getLogger(ChatClient.class);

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
        this.clientName = clientName;

        try {
            socket = new Socket(host, port);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));

            startListening();

            send(Message.connect(clientName));

        } catch (IOException e) {
            log.error("Failed to connect {}: {}", clientName, e.getMessage());
            notifyListeners(listener -> listener.onConnectionError("Failed to connect: " + e.getMessage()));
            closeConnect();
        }
    }

    public void sendMessageToChat(String text) {
        if (text == null || text.isBlank()) return;
        send(Message.sendMessage(clientName, text));
    }

    private void startListening() {
        listenerThread = new Thread(() -> {
            try {
                String line;
                while ((line = in.readLine()) != null) {
                    try {
                        Message message = JSONUtils.fromJson(line, Message.class);

                        switch (message.getType()) {
                            case CONNECT_ACK -> notifyListeners(ChatClientEvents::onConnected);
                            case USER_LIST -> notifyListeners(listener ->
                                    listener.onUserList(message.getUserNames())
                            );
                            case MESSAGE -> notifyListeners(listener ->
                                    listener.onChatMessage(
                                            message.getUserName(),
                                            message.getText(),
                                            message.getCreated()
                                    ));
                            case ERROR -> notifyListeners(listener ->
                                    listener.onServerError(message.getText())
                            );
                            case DISCONNECT -> closeConnect();
                        }

                    } catch (JsonProcessingException e) {
                        log.warn(() -> "Invalid JSON from server.");
                    }
                }
            } catch (IOException e) {
                log.error("Listener stopped unexpectedly: {}", e.getMessage());
                notifyListeners(listener ->
                        listener.onConnectionError("Connection lost: " + e.getMessage()));
                closeConnect();
            }
        });
        listenerThread.start();
    }

    public void disconnect() {
        send(Message.disconnect(clientName));
        closeConnect();
    }

    private void notifyListeners(Consumer<ChatClientEvents> consumer) {
        listeners.forEach(consumer);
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
                notifyListeners(l -> l.onConnectionError("Error sending message: " + e.getMessage()));
                closeConnect();
            }
        }
    }

    private void closeConnect() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException ignored) {
            log.error("Error closing client socket.");
        }
        if (listenerThread != null && listenerThread.isAlive()) {
            try {
                listenerThread.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        notifyListeners(ChatClientEvents::onDisconnected);
        log.info("Client {} disconnected.", clientName);
    }
}
