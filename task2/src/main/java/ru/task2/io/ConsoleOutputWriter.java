package ru.task2.io;

import java.io.PrintWriter;

public class ConsoleOutputWriter implements OutputWriter {
    @Override
    public void write(String data) {
        try (PrintWriter writer = new PrintWriter(System.out)) {
            writer.print(data);
        }
    }
}
