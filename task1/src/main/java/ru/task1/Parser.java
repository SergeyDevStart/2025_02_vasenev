package ru.task1;

import java.util.Optional;

public class Parser {
    public Optional<Integer> parse(String input) {
        Optional<Integer> result = Optional.empty();
        if (input == null) {
            return result;
        }
        try {
            result =  Optional.of(Integer.parseInt(input.trim()));
        } catch (NumberFormatException e) {
            System.out.println("Введите целое число.");
        }
        return result;
    }
}
