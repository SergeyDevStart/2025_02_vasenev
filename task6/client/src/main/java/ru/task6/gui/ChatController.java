package ru.task6.gui;

import ru.task6.client.ChatClient;

public class ChatController implements ChatUiActions {
    private final ChatClient client;
    private String userName;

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
            this.userName = trimName(username);
            client.connect(this.userName, host, port);
        }
    }
    private String trimName(String name) {
        return name.length() > 15 ? name.substring(0, 15) : name;
    }

    public String getUserName() {
        return userName;
    }
}
