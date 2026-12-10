package com.akr.mokujin.core.concurrency;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class AtomicExample {

    public static void example() {
        log.info("--- RUNNING ATOMIC EXAMPLES ---");

        // Demonstrates basic atomic operations.
        showAtomicOperations();

        // Safely increments shared state from multiple threads.
        showConcurrentIncrement();

        // Atomically updates a value using a function.
        showAtomicUpdate();

        // Demonstrates compare-and-set (CAS).
        showCompareAndSet();

        // Demonstrates an atomic reference to an object.
        showAtomicReference();
    }

    static void showAtomicOperations() {
        final AtomicInteger counter = new AtomicInteger(10);

        log.info("Initial value: {}", counter.get());

        counter.set(20);
        log.info("After set: {}", counter.get());

        log.info("Increment and get: {}", counter.incrementAndGet());
        log.info("Get and increment: {}", counter.getAndIncrement());
        log.info("Current value: {}", counter.get());

        log.info("Add and get: {}", counter.addAndGet(10));
    }

    static void showConcurrentIncrement() {
        final AtomicInteger counter = new AtomicInteger();

        final Thread first = new Thread(() -> increment(counter), "worker-1");
        final Thread second = new Thread(() -> increment(counter), "worker-2");

        first.start();
        second.start();

        join(first);
        join(second);

        log.info("Expected: 20000 | Actual: {}", counter.get());
    }

    static void increment(AtomicInteger counter) {
        for (int iteration = 0; iteration < 10_000; iteration++) {
            counter.incrementAndGet();
        }
    }

    static void showAtomicUpdate() {
        final AtomicInteger value = new AtomicInteger(10);

        value.updateAndGet(current -> current * 2);

        log.info("Updated value: {}", value.get());
    }

    static void showCompareAndSet() {
        final AtomicInteger value = new AtomicInteger(10);

        final boolean firstUpdate = value.compareAndSet(10, 20);
        final boolean secondUpdate = value.compareAndSet(10, 30);

        log.info("First CAS succeeded: {}", firstUpdate);
        log.info("Second CAS succeeded: {}", secondUpdate);
        log.info("Final value: {}", value.get());
    }

    static void showAtomicReference() {
        final AtomicReference<String> status = new AtomicReference<>("PENDING");

        final boolean updated = status.compareAndSet("PENDING", "COMPLETED");

        log.info("Status updated: {}", updated);
        log.info("Current status: {}", status.get());
    }

    static void join(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}