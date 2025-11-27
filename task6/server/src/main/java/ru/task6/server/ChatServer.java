package ru.task6.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.task6.common.Message;
import ru.task6.common.MessageType;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ChatServer {
    private static final Logger log = LogManager.getLogger(ChatServer.class);

    private ServerSocket serverSocket;
    private final ConcurrentHashMap<String, ClientHandler> clients;
    private final ExecutorService pool;
    private final int port;
    private volatile boolean isRunning;

    public ChatServer(int port) {
        this.port = port;
        this.clients = new ConcurrentHashMap<>();
        this.pool = Executors.newCachedThreadPool();
    }

    public void start() {
        isRunning = true;
        try {
            serverSocket = new ServerSocket(port);
            log.info(() -> "The server is running on port: " + port);

            while (isRunning) {
                Socket clientSocket = serverSocket.accept();
                pool.execute(new ClientHandler(clientSocket, this));
            }
        } catch (IOException e) {
            log.error("Failed to start server: {}", e.getMessage());
        } finally {
            shutdown();
        }
    }

    public boolean registerClient(String clientName, ClientHandler handler) {
        return clients.putIfAbsent(clientName, handler) == null;
    }

    public void removeClient(String clientName) {
        clients.remove(clientName);
    }

    public void broadcast(Message message) {
        clients.values().forEach(client -> client.send(message));
    }

    public void broadcastUserList() {
        List<String> userList = new ArrayList<>(clients.keySet());
        broadcast(Message.builder().
                type(MessageType.SYSTEM_USER_LIST).
                userNames(userList)
                .build()
        );
    }

    public void notifyUserJoined(String userName) {
        broadcast(Message.builder()
                .type(MessageType.SYSTEM_MESSAGE)
                .textMessage(userName + " joined the chat")
                .build());
        broadcastUserList();
    }

    public void notifyUserLeft(String userName) {
        broadcast(Message.builder()
                .type(MessageType.SYSTEM_MESSAGE)
                .textMessage(userName + " left the chat")
                .build());
        broadcastUserList();
    }

    private void shutdown() {
        isRunning = false;
        log.info(() -> "Shutting down server.");

        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            log.error("Error closing server.{}", e.getMessage());
        }

        pool.shutdown();
        try {
            if (!pool.awaitTermination(3, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        clients.values().forEach(ClientHandler::handleDisconnect);
        clients.clear();

        log.info(() -> "Server shutdown complete.");
    }
}
