package ru.task6.presenter;

import ru.task6.gui.ChatUiWindow;
import ru.task6.gui.ConnectionWindow;

import javax.swing.*;
import java.time.LocalDateTime;
import java.util.List;

public class GUIPresenter implements ChatClientEvents {
    private final ConnectionWindow connectionWindow;
    private final ChatUiWindow chatWindow;

    public GUIPresenter(ConnectionWindow connectionWindow, ChatUiWindow chatWindow) {
        this.connectionWindow = connectionWindow;
        this.chatWindow = chatWindow;
    }

    @Override
    public void onConnected(String userName) {
        SwingUtilities.invokeLater(() -> {
            boolean sameUser = chatWindow.getUserName().equals(userName);
            chatWindow.setUserName(userName);

            connectionWindow.hideWindow();
            chatWindow.showWindow(sameUser);
        });
    }

    @Override
    public void onDisconnected() {
        SwingUtilities.invokeLater(() -> {
            chatWindow.hideWindow();
            connectionWindow.showWindow();
        });
    }

    @Override
    public void onConnectionError(String error) {
        SwingUtilities.invokeLater(() -> {
            chatWindow.hideWindow();
            connectionWindow.showWindow();
            connectionWindow.showError(error);
        });
    }

    @Override
    public void onServerError(String error) {
        SwingUtilities.invokeLater(() ->
                chatWindow.showError(error)
        );
    }

    @Override
    public void onChatMessage(String userName, String text, LocalDateTime timestamp) {
        SwingUtilities.invokeLater(() -> chatWindow.addMessage(userName, text, timestamp));
    }

    @Override
    public void onUserList(List<String> users) {
        SwingUtilities.invokeLater(() -> chatWindow.updateUserList(users));
    }

    @Override
    public void onSystemMessage(String text, LocalDateTime timestamp) {
        SwingUtilities.invokeLater(() -> chatWindow.addSystemMessage(text, timestamp));
    }
}
