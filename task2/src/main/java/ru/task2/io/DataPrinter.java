package ru.task2.io;

import java.util.Map;

public class DataPrinter {
    private final OutputWriter output;

    private DataPrinter(OutputWriter output) {
        this.output = output;
    }

    public void print(String value) {
        output.write(value);
    }

    public static DataPrinter createPrinter(Map<String, String> args) {
        if (args.containsKey("out")) {
            return new DataPrinter(new FileOutputWriter(args.get("out")));
        } else {
            return new DataPrinter(new ConsoleOutputWriter());
        }
    }
}
