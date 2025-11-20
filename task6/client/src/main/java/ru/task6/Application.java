package ru.task6;

import ru.task6.client.ChatClient;
import ru.task6.gui.ChatClientEvents;
import ru.task6.gui.ChatController;
import ru.task6.gui.ChatUiWindow;
import ru.task6.gui.ConnectionWindow;

import javax.swing.*;


public class Application {
    private ChatClient client;
    private ChatController controller;

    private ConnectionWindow connectionWindow;
    private ChatUiWindow chatUiWindow;

    public void start() {
        client = new ChatClient();
        controller = new ChatController(client);

        connectionWindow = new ConnectionWindow();
        chatUiWindow = new ChatUiWindow();

        connectionWindow.setActions(controller);
        chatUiWindow.setActions(controller);

        client.addListener(connectionWindow);
        client.addListener(chatUiWindow);
        client.addListener(new ChatClientEvents() {
            @Override
            public void onConnected() {
                showChatWindow();
            }

            @Override
            public void onDisconnected() {
                showConnectionWindow();
            }
        });

        showConnectionWindow();
    }

    private void showConnectionWindow() {
        connectionWindow.showConnectionWindow();
    }

    private void showChatWindow() {
        chatUiWindow.showChatGUI(controller.getUserName());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Application().start());
    }
}
