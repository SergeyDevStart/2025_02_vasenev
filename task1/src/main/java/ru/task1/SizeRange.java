package ru.task1;

public enum SizeRange {
    MIN(1), MAX(32);

    private final int value;

    SizeRange(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
