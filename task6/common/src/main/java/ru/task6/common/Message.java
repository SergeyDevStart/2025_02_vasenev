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

    private Message() { }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final Message message = new Message();

        public Message build() {
            return message;
        }

        public Builder type(MessageType type) {
            message.type = type;
            return this;
        }

        public Builder userName(String userName) {
            message.userName = userName;
            return this;
        }

        public Builder textMessage(String text) {
            message.text = text;
            return this;
        }

        public Builder userNames(List<String> userNames) {
            message.userNames = userNames;
            return this;
        }

        public Builder timestamp(LocalDateTime timestamp) {
            message.created = timestamp;
            return this;
        }
    }

    public MessageType getType() {
        return type;
    }

    public String getUserName() {
        return userName;
    }

    public String getText() {
        return text;
    }

    public List<String> getUserNames() {
        return userNames;
    }

    public LocalDateTime getCreated() {
        return created;
    }
}
