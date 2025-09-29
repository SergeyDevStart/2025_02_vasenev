package ru.task1;

public class TablePrinter {
    private final int size;
    private final int cellWidth;
    private final String separator;

    public TablePrinter(int size) {
        this.size = size;
        this.cellWidth = String.valueOf(size * size).length();
        this.separator = buildSeparator();
    }

    public void printTable() {
        printHeader();
        System.out.println(separator);
        for (int i = 1; i <= size; i++) {
            printRow(i);
            System.out.println(separator);
        }
    }

    private void printHeader() {
        System.out.print("  |");
        for (int i = 1; i <= size; i++) {
            System.out.print(printCell(i, cellWidth));
            if (i < size) {
                System.out.print("|");
            }
        }
        System.out.println();
    }

    private void printRow(int value) {
        System.out.print(printCell(value, 2) + "|");
        for (int i = 1; i <= size; i++) {
            System.out.print(printCell(i * value, cellWidth));
            if (i < size) {
                System.out.print("|");
            }
        }
        System.out.println();
    }

    private String printCell(int number, int width) {
        String value = String.valueOf(number);
        int space = width - value.length();
        return space > 0 ? " ".repeat(space) + value : value;
    }

    private String buildSeparator() {
        StringBuilder sb = new StringBuilder();
        sb.append("--+");
        for (int i = 1; i < size; i++) {
            sb.append("-".repeat(cellWidth)).append("+");
        }
        sb.append("-".repeat(cellWidth));
        return sb.toString();
    }
}
