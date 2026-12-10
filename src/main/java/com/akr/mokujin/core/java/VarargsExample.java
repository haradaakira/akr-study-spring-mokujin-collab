package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class VarargsExample {

    public static void example() {
        // Accepts zero or more arguments of the same type.
        showBasicVarargs();

        // Demonstrates that varargs are treated internally as an array.
        showVarargsAsArray();

        // Combines regular parameters with a varargs parameter.
        showRegularParameterWithVarargs();

        // Returns a value calculated from multiple arguments.
        showVarargsReturnValue();

        // Passes an existing array to a varargs method.
        showArrayAsVarargs();

        // Demonstrates varargs with objects.
        showObjectVarargs();
    }

    static void showBasicVarargs() {
        logValues();
        logValues("Java");
        logValues("Java", "Spring", "Docker");
    }

    static void logValues(String... values) {
        log.info("Values: {}", Arrays.toString(values));
    }

    static void showVarargsAsArray() {
        printNumbers(10, 20, 30);
    }

    static void printNumbers(int... numbers) {
        log.info("Number of arguments: {}", numbers.length);

        for (int number : numbers) {
            log.info("Number: {}", number);
        }
    }

    static void showRegularParameterWithVarargs() {
        logMessage("Technologies", "Java", "Spring", "PostgreSQL");
    }

    static void logMessage(String title, String... values) {
        log.info("{}: {}", title, String.join(", ", values));
    }

    static void showVarargsReturnValue() {
        final int total = sum(10, 20, 30, 40);

        log.info("Total: {}", total);
    }

    static int sum(int... numbers) {
        int total = 0;

        for (int number : numbers) {
            total += number;
        }

        return total;
    }

    static void showArrayAsVarargs() {
        final int[] numbers = {5, 10, 15};

        log.info("Array total: {}", sum(numbers));
    }

    static void showObjectVarargs() {
        printObjects(
                "Java",
                21,
                true,
                new StringBuilder("Mokujin")
        );
    }

    static void printObjects(Object... values) {
        for (Object value : values) {
            log.info(
                    "Value: {} | Type: {}",
                    value,
                    value.getClass().getSimpleName()
            );
        }
    }
}