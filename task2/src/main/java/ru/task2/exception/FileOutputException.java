package ru.task2.exception;

public class FileOutputException extends RuntimeException {
    public FileOutputException(String message, Throwable cause) {
        super(message, cause);
    }
}
