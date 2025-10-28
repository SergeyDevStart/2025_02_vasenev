package ru.task4.application;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.function.LongToDoubleFunction;

public class ParallelCalculator {
    private static final Logger log = LogManager.getLogger(ParallelCalculator.class);
    private static final int cores = Runtime.getRuntime().availableProcessors();

    public double calculate(LongToDoubleFunction function, long n) throws ExecutionException, InterruptedException {
        double totalResult = 0.0;

        List<Future<Double>> futures = new ArrayList<>();

        long startTime = System.nanoTime();

        try (ExecutorService executor = Executors.newFixedThreadPool(cores)) {
            long rangeOfTask = n / cores;
            for (int i = 0; i < cores; i++) {
                long from = rangeOfTask * i + 1;
                long to = (i == cores - 1) ? n : rangeOfTask * (i + 1);
                Task task = new Task(i, function, from, to);
                futures.add(executor.submit(task::call));
            }

            for (Future<Double> future : futures) {
                totalResult += future.get();
            }
        }

        long endTime = System.nanoTime();

        log.info(() -> "All tasks completed. Time=" +
                TimeUnit.NANOSECONDS.toMillis(endTime - startTime) + " ms");

        return totalResult;
    }
}
