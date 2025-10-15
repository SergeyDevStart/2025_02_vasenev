package ru.task2.exception;

public class ErrorCreatingShapeException extends Exception {
    private final String shapeType;

    public ErrorCreatingShapeException(String shapeType, String message) {
        super(message);
        this.shapeType = shapeType;
    }

    public String getShapeType() {
        return shapeType;
    }
}
