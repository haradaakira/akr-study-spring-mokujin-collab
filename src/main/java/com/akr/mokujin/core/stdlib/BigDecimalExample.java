package com.akr.mokujin.core.stdlib;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class BigDecimalExample {

    public static void example() {
        log.info("--- RUNNING BIG DECIMAL EXAMPLES ---");

        // Demonstrates safe ways to create BigDecimal values.
        showCreation();

        // Demonstrates basic arithmetic operations.
        showArithmetic();

        // Demonstrates comparison using equals() and compareTo().
        showComparison();

        // Demonstrates scale, precision, and rounding.
        showScaleAndRounding();

        // Demonstrates why BigDecimal should not be created directly from double.
        showDoublePrecisionProblem();

        // Demonstrates that BigDecimal is immutable.
        showImmutability();

        // Demonstrates useful constants and methods.
        showUtilities();
    }

    static void showCreation() {
        final BigDecimal fromString = new BigDecimal("10.50");
        final BigDecimal fromValueOf = BigDecimal.valueOf(10.50);

        log.info("From String: {}", fromString);
        log.info("From valueOf(): {}", fromValueOf);
    }

    static void showArithmetic() {
        final BigDecimal first = new BigDecimal("100.00");
        final BigDecimal second = new BigDecimal("25.50");

        log.info("Addition: {}", first.add(second));
        log.info("Subtraction: {}", first.subtract(second));
        log.info("Multiplication: {}", first.multiply(second));
        log.info("Division: {}", first.divide(second, 2, RoundingMode.HALF_UP));
    }

    static void showComparison() {
        final BigDecimal first = new BigDecimal("10.0");
        final BigDecimal second = new BigDecimal("10.00");

        log.info("equals(): {}", first.equals(second));
        log.info("compareTo(): {}", first.compareTo(second));
        log.info("Same numeric value: {}", first.compareTo(second) == 0);
        log.info("First greater than second: {}", first.compareTo(second) > 0);
        log.info("First lower than second: {}", first.compareTo(second) < 0);
    }

    static void showScaleAndRounding() {
        final BigDecimal value = new BigDecimal("123.4567");

        log.info("Value: {}", value);
        log.info("Scale: {}", value.scale());
        log.info("Precision: {}", value.precision());
        log.info("HALF_UP: {}", value.setScale(2, RoundingMode.HALF_UP));
        log.info("DOWN: {}", value.setScale(2, RoundingMode.DOWN));
        log.info("UP: {}", value.setScale(2, RoundingMode.UP));
    }

    static void showDoublePrecisionProblem() {
        final BigDecimal unsafe = new BigDecimal(0.1);
        final BigDecimal safe = new BigDecimal("0.1");

        log.info("Created from double: {}", unsafe);
        log.info("Created from String: {}", safe);
    }

    static void showImmutability() {
        final BigDecimal original = new BigDecimal("100.00");
        final BigDecimal result = original.add(new BigDecimal("50.00"));

        log.info("Original: {}", original);
        log.info("Result: {}", result);
    }

    static void showUtilities() {
        final BigDecimal value = new BigDecimal("-150.75");

        log.info("Absolute value: {}", value.abs());
        log.info("Sign: {}", value.signum());
        log.info("Maximum: {}", value.max(new BigDecimal("100.00")));
        log.info("Minimum: {}", value.min(new BigDecimal("100.00")));
        log.info("Zero: {}", BigDecimal.ZERO);
        log.info("One: {}", BigDecimal.ONE);
        log.info("Ten: {}", BigDecimal.TEN);
    }
}