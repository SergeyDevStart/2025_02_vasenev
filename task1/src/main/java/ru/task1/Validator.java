package ru.task1;

public class Validator {
    public void valueCheck(int value) {
        if (value < 1 || value > 32) {
            throw new IllegalArgumentException("Число должно быть в диапазоне от 1 до 32.");
        }
    }
}
