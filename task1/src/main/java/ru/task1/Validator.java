package ru.task1;

import java.util.Scanner;

public class Validator {
    public int valueCheck(Scanner scanner) {
        int value;
        while (true) {
            System.out.print("Введите число от 1 до 32: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Ввод не должен быть пустым.");
                continue;
            }
            try {
                value = Integer.parseInt(input);
                if (value >= 1 && value <= 32) {
                    return value;
                } else {
                    System.out.println("Число должно быть в диапазоне от 1 до 32.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }
}
