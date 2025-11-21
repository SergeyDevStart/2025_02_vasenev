package ru.task6.controller;

import ru.task6.client.ChatClient;

public class ChatController implements ChatUiActions {
    private final ChatClient client;

    public ChatController(ChatClient client) {
        this.client = client;
    }

    @Override
    public void sendMessage(String text) {
        client.sendMessageToChat(text);
    }

    @Override
    public void disconnect() {
        client.disconnect();
    }

    @Override
    public void connect(String username, String host, int port) {
        if (username != null && !username.isBlank()) {
            client.connect(trimName(username), host, port);
        }
    }
    private String trimName(String name) {
        int maxUserNameLength = 15;
        return name.length() > maxUserNameLength ? name.substring(0, maxUserNameLength) : name;
    }
}
