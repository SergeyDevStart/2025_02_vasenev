package ru.task2;

import java.util.HashMap;
import java.util.Map;

public class CmdHandler {
    public static Map<String, String> process(String[] args) {
        Map<String, String> argsValues = new HashMap<>();

        if (args.length == 0) {
            throw new IllegalArgumentException("No input parameters");
        }

        if (args.length != 1 && args.length != 3) {
            throw new IllegalArgumentException("Usage: input.txt [-f output.txt]");
        }

        argsValues.put("in", args[0]);

        if (args.length == 3) {
            if (!"-f".equalsIgnoreCase(args[1])) {
                throw new IllegalArgumentException("Unknown argument: " + args[1]);
            }
            argsValues.put("out", args[2]);
        }

        return argsValues;
    }
}
