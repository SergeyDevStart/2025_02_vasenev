package ru.task5.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Consumer implements Runnable {
    private static final Logger log = LoggerFactory.getLogger(Consumer.class);

    private final long id;
    private final long consumerTime;
    private final Storage storage;

    public Consumer(long id, long consumerTime, Storage storage) {
        this.id = id;
        this.consumerTime = consumerTime;
        this.storage = storage;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Resource resource = storage.take(id);
                Thread.sleep(consumerTime);
                log.info("Consumer id={} consumed resource id={}.", id, resource.id());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            log.info("Consumer id={} completed work", id);
        }
    }
}
