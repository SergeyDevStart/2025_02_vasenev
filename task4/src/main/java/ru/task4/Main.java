package ru.task4;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.task4.application.FunctionType;
import ru.task4.application.ParallelCalculator;

import java.util.Scanner;
import java.util.concurrent.ExecutionException;
import java.util.function.LongToDoubleFunction;

public class Main {
    private static final Logger log = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParallelCalculator calculator = new ParallelCalculator();

        System.out.println("""
                Выберете тип функции:
                1 - Ряд 1/n²
                2 - Телескопический ряд 1/[n(n+1)]
                Ваш выбор:
                """);
        int functionNum = scanner.nextInt();

        System.out.println("Введите N: ");
        long n = scanner.nextLong();

        LongToDoubleFunction function = switch (functionNum) {
            case 1 -> FunctionType.SQUARE_RECIPROCAL.getFunction();
            case 2 -> FunctionType.TELESCOPIC.getFunction();
            default -> throw new IllegalArgumentException("Некорректный ввод.");
        };

        try {
            final double sum = calculator.calculate(function, n);
            log.info(() -> "Application completed calculations. Total result: " + sum);
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
