package com.akr.mokujin.core.concurrency;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class SynchronizationExample {

    public static void example() {
        log.info("--- RUNNING SYNCHRONIZATION EXAMPLES ---");

        // Demonstrates a race condition when multiple threads modify shared state.
        showRaceCondition();

        // Protects a complete method using synchronized.
        showSynchronizedMethod();

        // Protects only a critical section using a synchronized block.
        showSynchronizedBlock();

        // Demonstrates synchronization using a dedicated lock object.
        showDedicatedLock();

        // Demonstrates safe visibility and modification of shared state.
        showThreadSafeCounter();
    }

    static void showRaceCondition() {
        final UnsafeCounter counter = new UnsafeCounter();

        runConcurrentIncrement(counter::increment);

        log.info("Unsafe counter - Expected: 20000 | Actual: {}", counter.getValue());
    }

    static void showSynchronizedMethod() {
        final SynchronizedCounter counter = new SynchronizedCounter();

        runConcurrentIncrement(counter::increment);

        log.info("Synchronized method - Expected: 20000 | Actual: {}", counter.getValue());
    }

    static void showSynchronizedBlock() {
        final BlockCounter counter = new BlockCounter();

        runConcurrentIncrement(counter::increment);

        log.info("Synchronized block - Expected: 20000 | Actual: {}", counter.getValue());
    }

    static void showDedicatedLock() {
        final DedicatedLockCounter counter = new DedicatedLockCounter();

        runConcurrentIncrement(counter::increment);

        log.info("Dedicated lock - Expected: 20000 | Actual: {}", counter.getValue());
    }

    static void showThreadSafeCounter() {
        final SynchronizedCounter counter = new SynchronizedCounter();

        runConcurrentIncrement(counter::increment);

        log.info("Thread-safe counter: {}", counter.getValue());
    }

    static void runConcurrentIncrement(Runnable increment) {
        final List<Thread> threads = new ArrayList<>();

        for (int threadNumber = 1; threadNumber <= 2; threadNumber++) {
            final Thread thread = new Thread(() -> {
                for (int iteration = 0; iteration < 10_000; iteration++) {
                    increment.run();
                }
            });

            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    static class UnsafeCounter {

        private int value;

        void increment() {
            value++;
        }

        int getValue() {
            return value;
        }
    }

    static class SynchronizedCounter {

        private int value;

        synchronized void increment() {
            value++;
        }

        synchronized int getValue() {
            return value;
        }
    }

    static class BlockCounter {

        private int value;

        void increment() {
            synchronized (this) {
                value++;
            }
        }

        int getValue() {
            synchronized (this) {
                return value;
            }
        }
    }

    static class DedicatedLockCounter {

        private final Object lock = new Object();
        private int value;

        void increment() {
            synchronized (lock) {
                value++;
            }
        }

        int getValue() {
            synchronized (lock) {
                return value;
            }
        }
    }
}