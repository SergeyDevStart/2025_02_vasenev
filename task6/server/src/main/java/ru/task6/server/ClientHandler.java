package ru.task6.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.task6.common.JSONUtils;
import ru.task6.common.Message;
import ru.task6.common.MessageType;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicBoolean;

public class ClientHandler implements Runnable {
    private static final Logger log = LogManager.getLogger(ClientHandler.class);

    private final Object writeLock = new Object();
    private final AtomicBoolean isDisconnected = new AtomicBoolean(false);

    private final Socket socket;
    private final ChatServer chatServer;
    private BufferedReader in;
    private BufferedWriter out;

    private volatile String currentClientName;

    public ClientHandler(Socket socket, ChatServer chatServer) {
        this.socket = socket;
        this.chatServer = chatServer;
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));

            String line;
            while ((line = in.readLine()) != null) {
                Message message = JSONUtils.fromJson(line, Message.class);
                handleTypeMessage(message);
            }

        } catch (IOException e) {
            log.warn("Client: {} disconnected (IO).",
                    currentClientName != null ? currentClientName : socket.getRemoteSocketAddress());
        } finally {
            handleDisconnect();
        }
    }

    private void handleTypeMessage(Message message) {
        if (message.getType() == null) {
            return;
        }
        switch (message.getType()) {
            case CONNECT -> handleConnect(message);
            case MESSAGE -> handleChatMessage(message);
            case DISCONNECT -> handleDisconnect();
        }
    }

    private void handleConnect(Message requestMessage) {
        String registerClientName = requestMessage.getUserName();

        if (registerClientName == null || registerClientName.trim().isBlank()) {
            send(Message.builder()
                    .type(MessageType.SYSTEM_ERROR)
                    .textMessage("Invalid name.")
                    .build()
            );
            return;
        }
        if (!chatServer.registerClient(registerClientName, this)) {
            send(Message.builder()
                    .type(MessageType.SYSTEM_ERROR)
                    .textMessage("Name already taken: " + registerClientName)
                    .build()
            );
            handleDisconnect();
            return;
        }

        this.currentClientName = registerClientName;

        log.info(() -> "Client: " + currentClientName + " connected.");

        send(Message.builder().type(MessageType.SYSTEM_CONNECT_ACK).build());

        chatServer.notifyUserJoined(currentClientName);
    }

    private void handleChatMessage(Message message) {
        chatServer.broadcast(Message.builder()
                .type(MessageType.MESSAGE)
                .userName(currentClientName)
                .textMessage(message.getText())
                .timestamp(LocalDateTime.now())
                .build()
        );
    }

    public void send(Message message) {
        synchronized (writeLock) {
            try {
                String jsonMsg = JSONUtils.toJson(message);
                out.write(jsonMsg);
                out.newLine();
                out.flush();
            } catch (IOException e) {
                log.error("Error sending message: {} {}", currentClientName, e.getMessage());
                handleDisconnect();
            }
        }
    }

    public void handleDisconnect() {
        if (!isDisconnected.compareAndSet(false, true)) {
            return;
        }

        if (out != null) {
            send(Message.builder().type(MessageType.DISCONNECT).build());
        }

        if (currentClientName != null) {
            chatServer.notifyUserLeft(currentClientName);
            chatServer.removeClient(currentClientName);

            log.info(() -> "Client: " + currentClientName + " disconnected.");

            currentClientName = null;
        }
        closeResources();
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
}
