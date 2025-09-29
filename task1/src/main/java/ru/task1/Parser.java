package ru.task1;

public class Parser {
    public Integer parse(String input) {
        int result;
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Ввод не должен быть пустым.");
        }
        try {
            result = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Введите целое число.");
        }
        return result;
    }
}
