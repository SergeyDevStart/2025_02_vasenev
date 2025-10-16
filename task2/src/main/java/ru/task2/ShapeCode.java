package ru.task2;

import java.util.Arrays;

public enum ShapeCode {
    CIRCLE, TRIANGLE, RECTANGLE;

    public static boolean contains(String value) {
        return Arrays.stream(values())
                .anyMatch(code -> code.name().equalsIgnoreCase(value));
    }

    public static boolean correspondsCode(ShapeCode code, String value) {
        return code.name().equalsIgnoreCase(value);
    }
}
