package ru.task4.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Callable;

public class Task implements Callable<Double> {
    private static final Logger log = LoggerFactory.getLogger(Task.class);

    private final long id;
    private final FunctionType type;
    private final long from;
    private final long to;

    public Task(long id, FunctionType type, long from, long to) {
        this.id = id;
        this.type = type;
        this.from = from;
        this.to = to;
    }

    @Override
    public Double call() {
        long startTime = System.currentTimeMillis();
        double sum = 0.0;
        for (long i = from; i <= to; i++) {
            switch (type) {
                case SQUARE_RECIPROCAL -> sum += 1.0 / (i * (double) i);
                case TELESCOPIC -> sum += (i * (i + 1.0));
            }
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        log.info("Task id={} | Range=[{} - {}] | Result={} | Time={} ms", id, from, to, sum, duration);

        return sum;
    }
}
