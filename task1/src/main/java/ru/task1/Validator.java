package ru.task1;

public class Validator {
    public boolean valueCheck(int value) {
        boolean valid = value > 0 && value < 33;
        if (!valid) {
            System.out.println("Число должно быть в диапазоне от 1 до 32.");
        }
        return valid;
    }
}
