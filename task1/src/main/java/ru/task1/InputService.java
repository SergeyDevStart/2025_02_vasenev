package ru.task1;

import java.util.Optional;
import java.util.Scanner;

public class InputService {
    private final Scanner scanner;
    private final Validator validator;
    private final Parser parser;

    public InputService(Scanner scanner, Validator validator, Parser parser) {
        this.scanner = scanner;
        this.validator = validator;
        this.parser = parser;
    }

    public Integer getValue() {
        while (true) {
            System.out.printf("Введите число от %d до %d: ", SizeRange.MIN.getValue(), SizeRange.MAX.getValue());
            String input = scanner.nextLine();
            Optional<Integer> optionalValue = parser.parse(input);
            if (optionalValue.isPresent()) {
                int result = optionalValue.get();
                if (validator.valueCheck(result)) {
                    return result;
                }
            }
        }
    }
}
