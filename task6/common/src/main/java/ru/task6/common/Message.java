package ru.task6.common;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class Message {
    private MessageType type;
    private String userName;
    private String text;
    private List<String> userNames = new ArrayList<>();
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime created = LocalDateTime.now();

    public Message() {
    }

    public Message(MessageType type, String userName, String text) {
        this.type = type;
        this.userName = userName;
        this.text = text;
    }

    public static Message connect(String userName) {
        Message message = new Message();
        message.setType(MessageType.CONNECT);
        message.setUserName(userName);
        return message;
    }

    public static Message sendMessage(String userName, String text) {
        Message message = new Message();
        message.setType(MessageType.MESSAGE);
        message.setUserName(userName);
        message.setText(text);
        return message;
    }

    public static Message disconnect(String userName) {
        Message message = new Message();
        message.setType(MessageType.DISCONNECT);
        message.setUserName(userName);
        return message;
    }

    public static Message error(String userName, String text) {
        Message message = new Message();
        message.setType(MessageType.ERROR);
        message.setUserName(userName);
        message.setText(text);
        return message;
    }

    public static Message userList(List<String> users) {
        Message message = new Message();
        message.setType(MessageType.USER_LIST);
        message.setUserNames(users);
        return message;
    }
    public static Message connectAck() {
        Message message = new Message();
        message.setType(MessageType.CONNECT_ACK);
        return message;
    }


    public MessageType getType() {
        return type;
    }

    public void setType(MessageType type) {
        this.type = type;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public List<String> getUserNames() {
        return userNames;
    }

    public void setUserNames(List<String> userNames) {
        this.userNames = userNames;
    }
}
