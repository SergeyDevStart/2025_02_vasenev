package ru.task1;

public class Validator {
    public boolean valueCheck(int value) {
        boolean valid = value > 0 && value < 33;
        if (!valid) {
            System.out.printf("Число должно быть в диапазоне от %d до %d: %n", SizeRange.MIN.getValue(), SizeRange.MAX.getValue());
        }
        return valid;
    }
}
