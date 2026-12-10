package com.akr.mokujin.core.concurrency;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class ThreadExample {

    public static void example() {
        log.info("--- RUNNING THREAD EXAMPLES ---");

        // Demonstrates the current executing thread.
        showCurrentThread();

        // Creates and starts a new thread using Runnable.
        showThreadCreation();

        // Demonstrates the difference between start() and run().
        showStartVsRun();

        // Waits for another thread to finish using join().
        showJoin();

        // Pauses the current thread using sleep().
        showSleep();

        // Demonstrates cooperative thread interruption.
        showInterruption();
    }

    static void showCurrentThread() {
        final Thread currentThread = Thread.currentThread();

        log.info("Current thread: {}", currentThread.getName());
        log.info("Thread id: {}", currentThread.threadId());
        log.info("Thread state: {}", currentThread.getState());
    }

    static void showThreadCreation() {
        final Runnable task = () ->
                log.info("Task running on: {}", Thread.currentThread().getName());

        final Thread thread = new Thread(task, "worker-thread");

        log.info("Before start: {}", thread.getState());

        thread.start();

        try {
            thread.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }

        log.info("After completion: {}", thread.getState());
    }

    static void showStartVsRun() {
        final Thread thread = new Thread(() ->
                log.info("Executing on: {}", Thread.currentThread().getName()),
                "start-example"
        );

        // run() executes normally on the current thread.
        thread.run();

        // start() creates a new thread and then invokes run().
        thread.start();

        try {
            thread.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    static void showJoin() {
        final Thread worker = new Thread(() -> {
            log.info("Worker started");

            try {
                Thread.sleep(300);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }

            log.info("Worker finished");
        });

        worker.start();

        try {
            worker.join();
            log.info("Main execution continues after worker");
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    static void showSleep() {
        log.info("Sleeping...");

        try {
            Thread.sleep(300);
            log.info("Awake");
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    static void showInterruption() {
        final Thread worker = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                // Simulates work.
            }

            log.info("Worker detected interruption and stopped");
        });

        worker.start();
        worker.interrupt();

        try {
            worker.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}