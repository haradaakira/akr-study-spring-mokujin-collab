package com.akr.mokujin.core.stdlib;

import com.akr.mokujin.entities.Car;
import com.akr.mokujin.enums.FuelType;
import com.akr.mokujin.enums.Transmission;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static com.akr.mokujin.entities.Car.createCarList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class OptionalExample {

    public static void example() {
        log.info("--- RUNNING OPTIONALS EXAMPLES ---");

        final List<Car> cars = createCarList();

        // Executes an action only when the Optional contains a car.
        showCarIfPresent(cars, 10L);

        // Extracts the car model and returns a default value when no car is found.
        showModelOrDefault(cars, 10L);

        // Returns an available car or throws an exception when the Optional is empty.
        showAvailableCarOrThrow(cars, 4L);

        // Returns the found car or lazily creates a default car when no result exists.
        showCarOrDefault(cars, 999L);

        // Executes one action when a car is present and another when it is absent.
        showCarResult(cars, 999L);

        // Checks whether an electric car exists by testing whether the Optional is present.
        showElectricCarExists(cars);
    }

    static void showCarIfPresent(List<Car> cars, Long id) {
        findCarById(cars, id)
                .ifPresent(car ->
                        log.info("Car found: {} {}", car.getBrand(), car.getModel())
                );
    }

    static void showModelOrDefault(List<Car> cars, Long id) {
        String model = findModelById(cars, id)
                .orElse("Unknown model");

        log.info("Model: {}", model);
    }

    static void showAvailableCarOrThrow(List<Car> cars, Long id) {
        Car car = findAvailableCarById(cars, id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Available car not found")
                );

        log.info("Available car: {} {}", car.getBrand(), car.getModel());
    }

    static void showCarOrDefault(List<Car> cars, Long id) {
        Car car = findCarById(cars, id)
                .orElseGet(OptionalExample::createDefaultCar);

        log.info("Default car: {} {}", car.getBrand(), car.getModel());
    }

    static void showCarResult(List<Car> cars, Long id) {
        findCarById(cars, id)
                .ifPresentOrElse(
                        car -> log.info("Car found: {} {}", car.getBrand(), car.getModel()),
                        () -> log.warn("Car not found")
                );
    }

    static void showElectricCarExists(List<Car> cars) {
        boolean electricCarExists = findFirstElectricCar(cars).isPresent();
        log.info("Electric car exists: {}", electricCarExists);
    }

    // Separated to method so that can read clearly
    static Optional<Car> findCarById(List<Car> cars, Long id) {
        return cars.stream()
                .filter(car -> car.getId().equals(id))
                .findFirst();
    }

    static Optional<Car> findFirstElectricCar(List<Car> cars) {
        return cars.stream()
                .filter(car -> car.getFuelType() == FuelType.ELECTRIC)
                .findFirst();
    }

    static Optional<String> findModelById(List<Car> cars, Long id) {
        return findCarById(cars, id)
                .map(Car::getModel);
    }

    static Optional<Car> findAvailableCarById(List<Car> cars, Long id) {
        return findCarById(cars, id)
                .filter(Car::isAvailable);
    }

    static Car createDefaultCar() {
        return new Car(0L, "Default", "Unknown", 0, BigDecimal.ZERO, 0, FuelType.GASOLINE, Transmission.MANUAL, Color.BLACK, 0, false
        );
    }
}