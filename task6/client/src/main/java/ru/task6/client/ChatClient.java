package ru.task6.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.task6.common.JSONUtils;
import ru.task6.common.Message;
import ru.task6.common.MessageType;

import java.io.*;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class ChatClient {
    private static final Logger log = LogManager.getLogger(ChatClient.class);
    private final Charset defaultCharset = StandardCharsets.UTF_8;

    private Thread listenerThread;
    private Socket socket;
    private BufferedReader in;
    private BufferedWriter out;
    private String clientName;

    public void connect(String host, int port, String clientName) {
        this.clientName = clientName;

        try {
            socket = new Socket(host, port);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream(), defaultCharset));
            out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), defaultCharset));

            startListening();

            send(Message.connect(clientName));
        } catch (IOException e) {
            log.error("Failed to connect {}: {}", clientName, e.getMessage());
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
                        if (message.getType() == MessageType.USER_LIST) {
                            System.out.println("Users online: " + message.getUserNames());
                        } else {
                            System.out.println(
                                    message.getUserName() +
                                    ": " + message.getCreated() +
                                    ": " + message.getText()
                            );
                        }
                    } catch (JsonProcessingException e) {
                        log.warn(() -> "Invalid JSON from server.");
                    }
                }
            } catch (IOException e) {
                if (socket.isClosed()) {
                    log.info(() -> "Listener stopped: client closed connection");
                } else {
                    log.error("Listener stopped unexpectedly: {}", e.getMessage());
                }
            }
        });
        listenerThread.start();
    }

    public void disconnect() {
        send(Message.disconnect(clientName));
        closeConnect();
    }

    private synchronized void send(Message message) {
        try {
            String jsonMsg = JSONUtils.toJson(message);
            out.write(jsonMsg);
            out.newLine();
            out.flush();
        } catch (IOException e) {
            log.error("Error sending message: {} {}", clientName, e.getMessage());
            closeConnect();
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
        log.info("Client {} disconnected.", clientName);
    }
}
