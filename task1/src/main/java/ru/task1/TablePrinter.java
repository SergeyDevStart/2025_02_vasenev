package ru.task1;

public class TablePrinter {
    private final int size;
    private final int cellWidth;

    public TablePrinter(int size) {
        this.size = size;
        this.cellWidth = String.valueOf(size * size).length();
    }

    public void printTable() {
        printHeader();
        printLine();
        for (int i = 1; i <= size; i++) {
            printRow(i);
            printLine();
        }
    }

    private void printHeader() {
        System.out.print("  |");
        for (int i = 1; i <= size; i++) {
            if (i < size) {
                System.out.printf("%" + cellWidth + "d|", i);
            } else {
                System.out.printf("%" + cellWidth + "d", i);
            }
        }
        System.out.println();
    }

    private void printRow(int value) {
        System.out.printf("%2d|", value);
        for (int j = 1; j <= size; j++) {
            if (j < size) {
                System.out.printf("%" + cellWidth + "d|", value * j);
            } else {
                System.out.printf("%" + cellWidth + "d", value * j);
            }
        }
        System.out.println();
    }

    private void printLine() {
        System.out.print("--+");
        for (int i = 1; i < size; i++) {
            System.out.print("-".repeat(cellWidth));
            System.out.print("+");
        }
        System.out.print("-".repeat(cellWidth));
        System.out.println();
    }
}
