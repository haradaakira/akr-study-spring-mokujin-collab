package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class StringBuilderExample {

    public static void example() {
        log.info("--- RUNNING STRING BUILDER EXAMPLES ---");

        // Creates a mutable sequence of characters.
        showCreation();

        // Appends values without creating a new String for each operation.
        showAppend();

        // Inserts content at a specific position.
        showInsert();

        // Replaces part of the current content.
        showReplace();

        // Deletes characters from the current content.
        showDelete();

        // Reverses the character sequence.
        showReverse();

        // Demonstrates length and internal capacity.
        showLengthAndCapacity();

        // Demonstrates method chaining.
        showMethodChaining();

        // Builds a String dynamically inside a loop.
        showDynamicStringCreation();
    }

    static void showCreation() {
        final StringBuilder builder = new StringBuilder("Java");

        log.info("Builder: {}", builder);
    }

    static void showAppend() {
        final StringBuilder builder = new StringBuilder();

        builder.append("Java")
                .append(" ")
                .append(21)
                .append(" ")
                .append(true);

        log.info("Appended content: {}", builder);
    }

    static void showInsert() {
        final StringBuilder builder = new StringBuilder("Java Core");

        builder.insert(5, "Modern ");

        log.info("Inserted content: {}", builder);
    }

    static void showReplace() {
        final StringBuilder builder =
                new StringBuilder("Java is difficult");

        builder.replace(
                builder.indexOf("difficult"),
                builder.length(),
                "powerful"
        );

        log.info("Replaced content: {}", builder);
    }

    static void showDelete() {
        final StringBuilder builder =
                new StringBuilder("Java Legacy Core");

        final int startIndex = builder.indexOf("Legacy ");
        final int endIndex = startIndex + "Legacy ".length();

        builder.delete(startIndex, endIndex);

        log.info("Content after deletion: {}", builder);
    }

    static void showReverse() {
        final StringBuilder builder =
                new StringBuilder("Java");

        builder.reverse();

        log.info("Reversed content: {}", builder);
    }

    static void showLengthAndCapacity() {
        final StringBuilder builder =
                new StringBuilder(30);

        builder.append("Java");

        log.info("Length: {}", builder.length());
        log.info("Capacity: {}", builder.capacity());
    }

    static void showMethodChaining() {
        final String result = new StringBuilder()
                .append("Java")
                .append(" ")
                .append("Core")
                .append(" ")
                .append("Examples")
                .toString();

        log.info("Result: {}", result);
    }

    static void showDynamicStringCreation() {
        final StringBuilder builder = new StringBuilder();

        for (int number = 1; number <= 5; number++) {
            if (!builder.isEmpty()) {
                builder.append(", ");
            }

            builder.append(number);
        }

        log.info("Dynamic content: {}", builder);
    }
}