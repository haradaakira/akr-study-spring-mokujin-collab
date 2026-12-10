package com.akr.mokujin.core.concurrency;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class LockExample {

    public static void example() {
        log.info("--- RUNNING LOCK EXAMPLES ---");

        // Protects shared state using an explicit Lock.
        showBasicLock();

        // Attempts to acquire a lock without waiting indefinitely.
        showTryLock();

        // Attempts to acquire a lock with a timeout.
        showTryLockWithTimeout();

        // Demonstrates an interruptible lock acquisition.
        showInterruptibleLock();

        // Demonstrates a fair ReentrantLock.
        showFairLock();
    }

    static void showBasicLock() {
        final SafeCounter counter = new SafeCounter();

        final Thread first = new Thread(() -> increment(counter), "worker-1");
        final Thread second = new Thread(() -> increment(counter), "worker-2");

        first.start();
        second.start();

        join(first);
        join(second);

        log.info("Expected: 20000 | Actual: {}", counter.getValue());
    }

    static void increment(SafeCounter counter) {
        for (int iteration = 0; iteration < 10_000; iteration++) {
            counter.increment();
        }
    }

    static void showTryLock() {
        final Lock lock = new ReentrantLock();

        if (lock.tryLock()) {
            try {
                log.info("Lock acquired without waiting");
            } finally {
                lock.unlock();
            }
        } else {
            log.info("Lock unavailable");
        }
    }

    static void showTryLockWithTimeout() {
        final Lock lock = new ReentrantLock();

        try {
            if (lock.tryLock(500, TimeUnit.MILLISECONDS)) {
                try {
                    log.info("Lock acquired within timeout");
                } finally {
                    lock.unlock();
                }
            } else {
                log.info("Could not acquire lock within timeout");
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    static void showInterruptibleLock() {
        final ReentrantLock lock = new ReentrantLock();

        lock.lock();

        final Thread worker = new Thread(() -> {
            try {
                log.info("Worker waiting for lock");
                lock.lockInterruptibly();

                try {
                    log.info("Worker acquired lock");
                } finally {
                    lock.unlock();
                }
            } catch (InterruptedException exception) {
                log.info("Worker interrupted while waiting for lock");
                Thread.currentThread().interrupt();
            }
        }, "interruptible-worker");

        worker.start();
        worker.interrupt();

        lock.unlock();
        join(worker);
    }

    static void showFairLock() {
        final ReentrantLock lock = new ReentrantLock(true);

        log.info("Fair lock: {}", lock.isFair());

        lock.lock();

        try {
            log.info("Executing protected operation");
        } finally {
            lock.unlock();
        }
    }

    static void join(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    static class SafeCounter {

        private final Lock lock = new ReentrantLock();
        private int value;

        void increment() {
            lock.lock();

            try {
                value++;
            } finally {
                lock.unlock();
            }
        }

        int getValue() {
            lock.lock();

            try {
                return value;
            } finally {
                lock.unlock();
            }
        }
    }
}