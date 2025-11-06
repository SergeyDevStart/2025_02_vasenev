package ru.task5.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Application {
    private static final Logger log = LoggerFactory.getLogger(Application.class);

    private final String propsFileName;
    private final Settings settings;
    private final List<Thread> producerThreads;
    private final List<Thread> consumerThreads;

    private long storageSize;
    private long prodCount;
    private long consCount;
    private long prodTime;
    private long consTime;
    private long appRunTime;

    public Application(String propsFileName) {
        this.propsFileName = propsFileName;
        this.settings = new Settings();
        this.producerThreads = new ArrayList<>();
        this.consumerThreads = new ArrayList<>();
    }

    public void run() {
        init();
        createWorkers();
        startWorkers();

        try {
            log.info("Application started. Working for {} ms.", appRunTime);
            Thread.sleep(appRunTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        stopWorkers();

        log.info("Application finished.");
    }

    private void init() {
        settings.load(propsFileName);
        storageSize = settings.getLongValue("storageSize");
        prodCount = settings.getLongValue("producerCount");
        consCount = settings.getLongValue("consumerCount");
        prodTime = settings.getLongValue("producerTimeMs");
        consTime = settings.getLongValue("consumerTimeMs");
        appRunTime = settings.getLongValue("appRunTimeMs");
    }

    private void createWorkers() {
        Storage storage = new Storage(storageSize);

        for (long i = 1; i <= prodCount; i++) {
            Producer producer = new Producer(i, prodTime, storage);
            Thread prodThread = new Thread(producer, "ProdThread: " + i);
            producerThreads.add(prodThread);
        }

        for (long i = 1; i <= consCount; i++) {
            Consumer consumer = new Consumer(i, consTime, storage);
            Thread consThread = new Thread(consumer, "ConsThread: " + i);
            consumerThreads.add(consThread);
        }
    }

    private void startWorkers() {
        log.info("Starting {} producers and {} consumers", prodCount, consCount);
        producerThreads.forEach(Thread::start);
        consumerThreads.forEach(Thread::start);
    }

    private void stopWorkers() {
        log.info("Stopping all workers.");

        Stream.concat(producerThreads.stream(), consumerThreads.stream())
                .forEach(t -> {
                    try {
                        t.interrupt();
                        t.join();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });

        log.info("All workers stopped.");
    }
}
