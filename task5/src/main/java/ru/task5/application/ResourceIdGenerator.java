package ru.task5.application;

public class ResourceIdGenerator {
    private static long counter = 1;

    public static synchronized long nextId() {
        return counter++;
    }
}
