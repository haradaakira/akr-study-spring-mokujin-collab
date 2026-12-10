package com.akr.mokujin.core.concurrency;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class ConcurrentCollectionsExample {

    public static void example() {
        log.info("--- RUNNING CONCURRENT COLLECTIONS EXAMPLES ---");

        // Demonstrates a thread-safe Map for concurrent access.
        showConcurrentHashMap();

        // Demonstrates atomic Map operations.
        showAtomicMapOperations();

        // Demonstrates a thread-safe List optimized for frequent reads.
        showCopyOnWriteArrayList();

        // Demonstrates a thread-safe non-blocking queue.
        showConcurrentLinkedQueue();

        // Demonstrates multiple threads safely modifying the same collection.
        showConcurrentModification();
    }

    static void showConcurrentHashMap() {
        final Map<String, Integer> scores = new ConcurrentHashMap<>();

        scores.put("Java", 90);
        scores.put("Spring", 95);
        scores.put("Docker", 85);

        log.info("Scores: {}", scores);
        log.info("Spring score: {}", scores.get("Spring"));
    }

    static void showAtomicMapOperations() {
        final ConcurrentHashMap<String, Integer> counters = new ConcurrentHashMap<>();

        counters.put("requests", 1);

        counters.putIfAbsent("errors", 0);
        counters.compute("requests", (key, value) -> value + 1);
        counters.computeIfAbsent("timeouts", key -> 0);
        counters.merge("requests", 1, Integer::sum);

        log.info("Counters: {}", counters);
    }

    static void showCopyOnWriteArrayList() {
        final List<String> services = new CopyOnWriteArrayList<>(
                List.of("Users", "Payments", "Orders")
        );

        for (String service : services) {
            log.info("Service: {}", service);

            if (service.equals("Payments")) {
                services.add("Notifications");
            }
        }

        log.info("Services after iteration: {}", services);
    }

    static void showConcurrentLinkedQueue() {
        final Queue<String> tasks = new ConcurrentLinkedQueue<>();

        tasks.offer("Task A");
        tasks.offer("Task B");
        tasks.offer("Task C");

        log.info("Next task: {}", tasks.peek());
        log.info("Processed task: {}", tasks.poll());
        log.info("Remaining tasks: {}", tasks);
    }

    static void showConcurrentModification() {
        final ConcurrentHashMap<Integer, String> values = new ConcurrentHashMap<>();

        final Thread first = new Thread(() -> addValues(values, 0, 1_000), "worker-1");
        final Thread second = new Thread(() -> addValues(values, 1_000, 2_000), "worker-2");

        first.start();
        second.start();

        join(first);
        join(second);

        log.info("Expected size: 2000 | Actual size: {}", values.size());
    }

    static void addValues(Map<Integer, String> values, int start, int end) {
        for (int index = start; index < end; index++) {
            values.put(index, "Value-" + index);
        }
    }

    static void join(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}