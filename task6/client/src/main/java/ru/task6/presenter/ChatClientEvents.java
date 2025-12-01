package ru.task6.presenter;

import java.time.LocalDateTime;
import java.util.List;

public interface ChatClientEvents {
    void onConnected(String userName);
    void onDisconnected();
    void onConnectionError(String error);

    void onChatMessage(String userName, String text, LocalDateTime timestamp);
    void onUserList(List<String> users);
    void onServerError(String error);
    void onSystemMessage(String text, LocalDateTime timestamp);
}
