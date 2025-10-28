package ru.task4.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ParallelCalculator {
    private static final Logger log = LoggerFactory.getLogger(ParallelCalculator.class);
    private static final int cores = Runtime.getRuntime().availableProcessors();

    public double calculate(FunctionType type, long n) throws ExecutionException, InterruptedException {
        double totalResult = 0.0;
        List<Future<Double>> futures = new ArrayList<>();

        long startTime = System.currentTimeMillis();

        try (ExecutorService executor = Executors.newFixedThreadPool(cores)) {
            long rangeOfTask = n / cores;
            for (int i = 0; i < cores; i++) {
                long from = rangeOfTask * i + 1;
                long to = (i == cores - 1) ? n : rangeOfTask * (i + 1);
                futures.add(executor.submit(new Task(i, type, from, to)));
            }

            for (Future<Double> future : futures) {
                totalResult += future.get();
            }
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        log.info("All tasks completed. Time={} ms", duration);
        return totalResult;
    }
}
