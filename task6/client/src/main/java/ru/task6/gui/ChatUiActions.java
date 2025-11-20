package ru.task6.gui;

public interface ChatUiActions {
    void connect(String username, String host, int port);
    void sendMessage(String text);
    void disconnect();
}
