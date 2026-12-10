package com.akr.mokujin.core.java;

import com.akr.mokujin.entities.Car;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public final class PatternMatchingExample {

    public static void example() {
        log.info("--- RUNNING PATTERN MATCHING EXAMPLES ---");

        // Traditional instanceof syntax used before Java 16.
        // First checks the runtime type, then requires an explicit cast.
        showTraditionalInstanceOf();

        // Modern pattern matching for instanceof.
        // Checks the type and creates the typed variable in the same expression.
        showPatternMatchingWithInstanceOf();

        // Pattern matching combined with additional boolean conditions.
        // The pattern variable can be reused directly after the instanceof check.
        showPatternMatchingWithGuard();

        // Demonstrates flow scoping.
        // The compiler keeps the pattern variable available only where its type is guaranteed.
        showFlowScoping();

        // Demonstrates handling several possible runtime types.
        // Each instanceof branch creates a variable with the correct inferred type.
        showPatternMatchingWithMultipleTypes();

        // Demonstrates Java 21 pattern matching for switch.
        // Includes type patterns, guarded cases with when, null handling, and default.
        showPatternMatchingWithSwitch();

        // Demonstrates how instanceof behaves with null.
        // A null value never matches a type pattern, so the else branch is executed.
        showPatternMatchingWithNull();
    }

    // Before Java 16
    private static void showTraditionalInstanceOf() {
        Object value = Car.createCarList().getFirst();

        if (value instanceof Car) {
            Car car = (Car) value;

            log.info("Traditional cast: {} {}", car.getBrand(), car.getModel());
        }
    }

    // Java 16+
    private static void showPatternMatchingWithInstanceOf() {
        Object value = Car.createCarList().getFirst();

        if (value instanceof Car car) {
            log.info("Pattern variable: {} {}", car.getBrand(), car.getModel());
        }
    }

    // Pattern matching with additional condition
    private static void showPatternMatchingWithGuard() {
        Object value = Car.createCarList().getFirst();

        if (value instanceof Car car
                && car.isAvailable()
                && car.getPrice().doubleValue() > 300_000) {

            log.info("Available premium car: {}", car.getModel());
        }
    }

    // Flow scoping
    private static void showFlowScoping() {
        Object value = "Spring Boot";

        if (!(value instanceof String text)) {
            return;
        }

        log.info("Uppercase: {}", text.toUpperCase());
        log.info("Length: {}", text.length());
    }

    // Multiple types
    private static void showPatternMatchingWithMultipleTypes() {

        List<Object> values = List.of(
                Car.createCarList().getFirst(),
                "Mokujin",
                2026,
                99.9,
                true
        );

        values.forEach(PatternMatchingExample::printValue);
    }

    private static void printValue(Object value) {

        if (value instanceof Car car) {
            log.info("Car: {} {}", car.getBrand(), car.getModel());

        } else if (value instanceof String text) {
            log.info("String: {}", text);

        } else if (value instanceof Integer number) {
            log.info("Integer: {}", number);

        } else if (value instanceof Double decimal) {
            log.info("Double: {}", decimal);

        } else if (value instanceof Boolean flag) {
            log.info("Boolean: {}", flag);

        } else {
            log.info("Unknown type");
        }
    }

    // Java 21
    private static void showPatternMatchingWithSwitch() {

        log.info(describe(Car.createCarList().getFirst()));
        log.info(describe("Java"));
        log.info(describe(21));
        log.info(describe(10.5));
        log.info(describe(null));
    }

    private static String describe(Object value) {

        return switch (value) {

            case null -> "Null value";

            case Car car when car.isAvailable() -> "Available car: %s %s"
                    .formatted(car.getBrand(), car.getModel());

            case Car car -> "Unavailable car: %s %s"
                    .formatted(car.getBrand(), car.getModel());

            case String text -> "Text: %s"
                    .formatted(text.toUpperCase());

            case Integer number when number > 0 -> "Positive integer: %d"
                    .formatted(number);

            case Integer number -> "Integer: %d"
                    .formatted(number);

            case Double decimal -> "Double: %.2f"
                    .formatted(decimal);

            default -> "Unknown type: %s"
                    .formatted(value.getClass().getSimpleName());
        };
    }

    private static void showPatternMatchingWithNull() {
        Object value = null;

        if (value instanceof Car car) {
            log.info(car.getModel());
        } else {
            log.info("Pattern matching ignores null values.");
        }
    }
}