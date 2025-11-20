package ru.task6.server;


import ru.task6.common.Config;

public class ServerMain {
    public static void main(String[] args) {
        Config config = new Config();
        ChatServer chatServer = new ChatServer(config.getPort("port"));
        chatServer.start();
    }
}
