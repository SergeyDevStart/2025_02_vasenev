package ru.task6.gui;

import java.time.LocalDateTime;
import java.util.List;

public interface ChatClientEvents {
    default void onConnected() {}
    default void onDisconnected() {}
    default void onConnectionError(String error) {}

    default void onChatMessage(String user, String text, LocalDateTime timestamp) {}
    default void onUserList(List<String> users) {}
    default void onServerError(String error) {}
}
