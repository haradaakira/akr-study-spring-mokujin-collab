package com.akr.mokujin.core.concurrency;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class ExecutorServiceExample {

    public static void example() {
        log.info("--- RUNNING EXECUTOR SERVICE EXAMPLES ---");

        // Executes Runnable tasks using a reusable thread pool.
        showRunnableExecution();

        // Executes Callable tasks that return values.
        showCallableExecution();

        // Executes multiple tasks and collects their results.
        showInvokeAll();

        // Demonstrates a fixed-size thread pool.
        showFixedThreadPool();

        // Demonstrates proper ExecutorService shutdown.
        showGracefulShutdown();
    }

    static void showRunnableExecution() {
        final ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            executor.submit(() ->
                    log.info("Runnable executed by: {}", Thread.currentThread().getName())
            );
        } finally {
            executor.shutdown();
        }
    }

    static void showCallableExecution() {
        final ExecutorService executor = Executors.newSingleThreadExecutor();

        try {
            final Callable<Integer> task = () -> {
                log.info("Callable executed by: {}", Thread.currentThread().getName());
                return 10 + 20;
            };

            final Future<Integer> future = executor.submit(task);

            log.info("Callable result: {}", future.get());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException exception) {
            throw new IllegalStateException("Task execution failed", exception);
        } finally {
            executor.shutdown();
        }
    }

    static void showInvokeAll() {
        final ExecutorService executor = Executors.newFixedThreadPool(3);

        final List<Callable<String>> tasks = List.of(
                () -> "Task A executed by " + Thread.currentThread().getName(),
                () -> "Task B executed by " + Thread.currentThread().getName(),
                () -> "Task C executed by " + Thread.currentThread().getName()
        );

        try {
            final List<Future<String>> results = executor.invokeAll(tasks);

            for (Future<String> result : results) {
                log.info(result.get());
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException exception) {
            throw new IllegalStateException("Task execution failed", exception);
        } finally {
            executor.shutdown();
        }
    }

    static void showFixedThreadPool() {
        final ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            for (int taskId = 1; taskId <= 5; taskId++) {
                final int currentTaskId = taskId;

                executor.submit(() ->
                        log.info(
                                "Task {} executed by {}",
                                currentTaskId,
                                Thread.currentThread().getName()
                        )
                );
            }
        } finally {
            executor.shutdown();
        }
    }

    static void showGracefulShutdown() {
        final ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(() -> log.info("Processing task before shutdown"));

        executor.shutdown();

        try {
            final boolean terminated = executor.awaitTermination(2, TimeUnit.SECONDS);

            if (!terminated) {
                log.warn("Executor did not terminate in time");
                executor.shutdownNow();
            }
        } catch (InterruptedException exception) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        log.info("Executor terminated: {}", executor.isTerminated());
    }
}