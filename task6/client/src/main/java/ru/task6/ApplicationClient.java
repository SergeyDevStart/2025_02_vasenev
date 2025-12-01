package ru.task6;

import ru.task6.client.ChatClient;
import ru.task6.controller.ChatController;
import ru.task6.gui.ChatUiWindow;
import ru.task6.gui.ConnectionWindow;
import ru.task6.presenter.GUIPresenter;

import javax.swing.*;


public class ApplicationClient {
    public void start() {
        ChatClient client = new ChatClient();
        ChatController controller = new ChatController(client);

        ConnectionWindow connectionWindow = new ConnectionWindow();
        ChatUiWindow chatUiWindow = new ChatUiWindow();

        GUIPresenter presenter = new GUIPresenter(connectionWindow, chatUiWindow);

        connectionWindow.setActions(controller);
        chatUiWindow.setActions(controller);

        client.addListener(presenter);

        connectionWindow.showWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ApplicationClient().start());
    }
}
