package ru.task4.application;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.TimeUnit;
import java.util.function.LongToDoubleFunction;

public class Task implements DoubleCallable {
    private static final Logger log = LogManager.getLogger(Task.class);

    private final long id;
    private final LongToDoubleFunction function;
    private final long from;
    private final long to;

    public Task(long id, LongToDoubleFunction function, long from, long to) {
        this.id = id;
        this.function = function;
        this.from = from;
        this.to = to;
    }

    @Override
    public double call() {
        long startTime = System.nanoTime();

        double sum = 0.0;
        for (long i = from; i <= to; i++) {
            sum += function.applyAsDouble(i);
        }

        final double totalSum  = sum;
        long endTime = System.nanoTime();

        log.info(() -> String.format(
                "Task id=%d | Range=[%d - %d] | Result=%f | Time=%d ms",
                id, from, to, totalSum, TimeUnit.NANOSECONDS.toMillis(endTime - startTime)
        ));

        return sum;
    }
}
