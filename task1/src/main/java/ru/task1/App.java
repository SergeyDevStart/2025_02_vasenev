package ru.task1;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Validator validator = new Validator();
        Parser parser = new Parser();
        InputService service = new InputService(scanner, validator, parser);
        TablePrinter tablePrinter = new TablePrinter(service.getValue());
        tablePrinter.printTable();
    }
}
