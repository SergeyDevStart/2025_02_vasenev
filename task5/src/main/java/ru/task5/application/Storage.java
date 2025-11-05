package ru.task5.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedList;
import java.util.Queue;

public class Storage {
    private static final Logger log = LoggerFactory.getLogger(Storage.class);

    private final Object lock = new Object();
    private final Queue<Resource> resources;
    private final long capacity;

    public Storage(long capacity) {
        this.resources = new LinkedList<>();
        this.capacity = capacity;
    }

    public void put(Resource resource, long producerId) throws InterruptedException {
        synchronized (lock) {
            while (resources.size() >= capacity) {
                log.info("Producer id={} is waiting. Storage is full.", producerId);
                lock.wait();
                log.info("Producer id={} resumed production.", producerId);
            }
            resources.offer(resource);
            log.info("Resource id={} delivered to storage — storage size={}", resource.id(), resources.size());
            lock.notifyAll();
        }
    }

    public Resource take(long consumerId) throws InterruptedException {
        synchronized (lock) {
            while (resources.isEmpty()) {
                log.info("Consumer id={} is waiting. Storage empty.", consumerId);
                lock.wait();
                log.info("Consumer id={} resumes consuming.", consumerId);
            }
            Resource resource = resources.poll();
            log.info("Resource id={} taken from storage — storage size={}", resource.id(), resources.size());
            lock.notifyAll();
            return resource;
        }
    }
}
