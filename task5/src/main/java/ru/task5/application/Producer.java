package ru.task5.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Producer implements Runnable {
    private static final Logger log = LoggerFactory.getLogger(Producer.class);

    private final long id;
    private final long  producerTime;
    private final Storage storage;

    public Producer(long id, long producerTime, Storage storage) {
        this.id = id;
        this.producerTime = producerTime;
        this.storage = storage;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(producerTime);
                Resource resource = new Resource(ResourceIdGenerator.nextId());
                log.info("Producer id={} created resource id={}.", id, resource.id());
                storage.put(resource, id);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            log.info("Producer id={} completed work", id);
        }
    }
}
