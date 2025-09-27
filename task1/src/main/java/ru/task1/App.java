package ru.task1;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Validator validator = new Validator();
        int value = validator.valueCheck(scanner);
        TablePrinter tablePrinter = new TablePrinter(value);
        tablePrinter.printTable();
    }
}
