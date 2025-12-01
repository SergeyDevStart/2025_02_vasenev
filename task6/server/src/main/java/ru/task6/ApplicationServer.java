package ru.task6;


import ru.task6.common.Config;
import ru.task6.server.ChatServer;

public class ApplicationServer {
    public static void main(String[] args) {
        Config config = new Config();
        ChatServer chatServer = new ChatServer(config.getPort("port"));
        chatServer.start();
    }
}
