package com.akr.mokujin.core.concurrency;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class CompletableFutureExample {

    public static void example() {
        log.info("--- RUNNING COMPLETABLE FUTURE EXAMPLES ---");

        // Executes an asynchronous task without returning a value.
        showRunAsync();

        // Executes an asynchronous task that returns a value.
        showSupplyAsync();

        // Transforms the result of a previous asynchronous operation.
        showThenApply();

        // Consumes a result without returning another value.
        showThenAccept();

        // Chains dependent asynchronous operations.
        showThenCompose();

        // Combines results from independent asynchronous operations.
        showThenCombine();

        // Waits for multiple asynchronous operations to complete.
        showAllOf();

        // Handles exceptions in an asynchronous pipeline.
        showExceptionHandling();
    }

    static void showRunAsync() {
        final CompletableFuture<Void> future = CompletableFuture.runAsync(() ->
                log.info("Running asynchronously on: {}", Thread.currentThread().getName())
        );

        future.join();
    }

    static void showSupplyAsync() {
        final CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            log.info("Supplying value on: {}", Thread.currentThread().getName());
            return "Java";
        });

        log.info("Result: {}", future.join());
    }

    static void showThenApply() {
        final CompletableFuture<String> future = CompletableFuture
                .supplyAsync(() -> "Java")
                .thenApply(language -> language + " 21")
                .thenApply(String::toUpperCase);

        log.info("Transformed result: {}", future.join());
    }

    static void showThenAccept() {
        CompletableFuture
                .supplyAsync(() -> "CompletableFuture")
                .thenAccept(result -> log.info("Consumed result: {}", result))
                .join();
    }

    static void showThenCompose() {
        final CompletableFuture<String> future = CompletableFuture
                .supplyAsync(() -> 10L)
                .thenCompose(CompletableFutureExample::findUserAsync);

        log.info("Composed result: {}", future.join());
    }

    static CompletableFuture<String> findUserAsync(Long id) {
        return CompletableFuture.supplyAsync(() -> "User-" + id);
    }

    static void showThenCombine() {
        final CompletableFuture<String> userFuture =
                CompletableFuture.supplyAsync(() -> "John");

        final CompletableFuture<Integer> scoreFuture =
                CompletableFuture.supplyAsync(() -> 95);

        final CompletableFuture<String> combined = userFuture.thenCombine(
                scoreFuture,
                (user, score) -> user + " has score " + score
        );

        log.info("Combined result: {}", combined.join());
    }

    static void showAllOf() {
        final CompletableFuture<String> first =
                CompletableFuture.supplyAsync(() -> "Java");

        final CompletableFuture<String> second =
                CompletableFuture.supplyAsync(() -> "Spring");

        final CompletableFuture<String> third =
                CompletableFuture.supplyAsync(() -> "Docker");

        CompletableFuture.allOf(first, second, third).join();

        log.info("Results: {}, {}, {}", first.join(), second.join(), third.join());
    }

    static void showExceptionHandling() {
        final CompletableFuture<String> future = CompletableFuture
                .<String>supplyAsync(() -> {
                    throw new IllegalStateException("Service unavailable");
                })
                .exceptionally(exception -> {
                    log.warn("Async operation failed: {}", exception.getMessage());
                    return "Fallback value";
                });

        log.info("Result after recovery: {}", future.join());
    }
}