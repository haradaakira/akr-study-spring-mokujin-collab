package com.akr.mokujin.core.stdlib;

import com.akr.mokujin.entities.Car;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.util.List;

import static com.akr.mokujin.entities.Car.createCarList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class ExceptionsExample {

    public static void example() {
        log.info("--- RUNNING EXCEPTIONS EXAMPLES ---");

        final List<Car> cars = createCarList();

        // Throwing and handling an unchecked exception
        showUncheckedException(cars);

        // Custom exception
        showCustomException(cars);

        // Multiple catch blocks
        showMultipleCatchExample();

        // Finally block
        showFinallyExample();

        // Try-with-resources
        showTryWithResourcesExample();

        // Exception propagation with throws
        showExceptionPropagation();

        // Validating method arguments
        showValidationExample();

        // Wrapping an exception while preserving the original cause
        showExceptionWrapping();
    }

    static void showUncheckedException(List<Car> cars) {
        try {
            final Car car = findCarById(cars, 999L);
            log.info("Car found: {}", car);
        } catch (IllegalArgumentException exception) {
            log.error("Could not find car: {}", exception.getMessage());
        }
    }

    static Car findCarById(List<Car> cars, Long id) {
        return cars.stream()
                .filter(car -> car.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Car not found: " + id)
                );
    }

    static void showCustomException(List<Car> cars) {
        try {
            final Car car = findAvailableCarById(cars, 10L);
            log.info("Available car: {}", car);
        } catch (CarNotAvailableException exception) {
            log.error("Availability error: {}", exception.getMessage());
        }
    }

    static Car findAvailableCarById(List<Car> cars, Long id) {
        final Car car = findCarById(cars, id);

        if (!car.isAvailable()) {
            throw new CarNotAvailableException(id);
        }

        return car;
    }

    static void showMultipleCatchExample() {
        try {
            final String value = "abc";
            final int number = Integer.parseInt(value);

            log.info("Parsed number: {}", number);
        } catch (NumberFormatException exception) {
            log.error("Invalid numeric value: {}", exception.getMessage());
        } catch (RuntimeException exception) {
            log.error("Unexpected runtime error", exception);
        }
    }

    static void showFinallyExample() {
        try {
            log.info("Processing operation");
            throw new IllegalStateException("Processing failed");
        } catch (IllegalStateException exception) {
            log.error("Operation error: {}", exception.getMessage());
        } finally {
            log.info("This block always executes");
        }
    }

    static void showTryWithResourcesExample() {
        final String content = """
                Toyota
                Honda
                Ford
                """;

        try (BufferedReader reader =
                     new BufferedReader(new StringReader(content))) {

            reader.lines()
                    .forEach(line -> log.info("Brand: {}", line));

        } catch (IOException exception) {
            log.error("Could not read content", exception);
        }
    }

    static void showExceptionPropagation() {
        try {
            processCarFile();
        } catch (IOException exception) {
            log.error("File processing failed", exception);
        }
    }

    static void processCarFile() throws IOException {
        throw new IOException("Car file could not be processed");
    }

    static void showValidationExample() {
        try {
            validatePrice(new BigDecimal("-100.00"));
        } catch (IllegalArgumentException exception) {
            log.error("Validation failed: {}", exception.getMessage());
        }
    }

    static void validatePrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("Price must not be null");
        }

        if (price.signum() < 0) {
            throw new IllegalArgumentException(
                    "Price must not be negative: " + price
            );
        }
    }

    static void showExceptionWrapping() {
        try {
            convertMileage("invalid");
        } catch (CarProcessingException exception) {
            log.error("Car processing failed", exception);
        }
    }

    static int convertMileage(String mileage) {
        try {
            return Integer.parseInt(mileage);
        } catch (NumberFormatException exception) {
            throw new CarProcessingException(
                    "Could not convert mileage: " + mileage,
                    exception
            );
        }
    }

    static class CarNotAvailableException extends RuntimeException {

        CarNotAvailableException(Long id) {
            super("Car is not available: " + id);
        }
    }

    static class CarProcessingException extends RuntimeException {

        CarProcessingException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}