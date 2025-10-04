package ru.task1;

public class TablePrinter {
    private final int size;
    private final int cellWidth;
    private final String separator;
    private final int builderCapacity;
    private final int firstCellWidth;

    public TablePrinter(int size) {
        this.size = size;
        this.cellWidth = String.valueOf(size * size).length();
        this.firstCellWidth = String.valueOf(size).length();
        this.builderCapacity = firstCellWidth + (cellWidth + 1) * size;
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
        StringBuilder sb = new StringBuilder(builderCapacity);
        sb.repeat(" ", firstCellWidth).append("|");
        for (int i = 1; i < size; i++) {
            printPadding(sb, i, cellWidth);
            sb.append(i).append("|");
        }
        printPadding(sb, size, cellWidth);
        sb.append(size);
        System.out.println(sb);
    }

    private void printRow(int value) {
        StringBuilder sb = new StringBuilder(builderCapacity);
        printPadding(sb, value, firstCellWidth);
        sb.append(value).append("|");
        for (int i = 1; i < size; i++) {
            printPadding(sb, i * value, cellWidth);
            sb.append(i * value).append("|");
        }
        printPadding(sb, size * value, cellWidth);
        sb.append(size * value);
        System.out.println(sb);
    }

    private void printPadding(StringBuilder sb, int number, int width) {
        String value = String.valueOf(number);
        int space = width - value.length();
        if (space > 0) {
            sb.repeat(' ', space);
        }
    }

    private String buildSeparator() {
        StringBuilder sb = new StringBuilder(builderCapacity);
        sb.repeat('-', firstCellWidth).append('+');
        for (int i = 1; i < size; i++) {
            sb.repeat('-', cellWidth).append('+');
        }
        sb.repeat('-', cellWidth);
        return sb.toString();
    }
}
