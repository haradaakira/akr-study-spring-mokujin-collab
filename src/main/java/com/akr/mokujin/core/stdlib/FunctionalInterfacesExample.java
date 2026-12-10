package com.akr.mokujin.core.stdlib;

import com.akr.mokujin.entities.Car;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import static com.akr.mokujin.entities.Car.createCarList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class FunctionalInterfacesExample {

    public static void example() {
        log.info("--- RUNNING FUNCTIONAL INTERFACES EXAMPLES ---");

        final List<Car> cars = createCarList();

        // Predicate<T>: receives T and returns boolean
        showPredicateExample(cars);

        // Function<T, R>: receives T and returns R
        showFunctionExample(cars);

        // Consumer<T>: receives T and returns nothing
        showConsumerExample(cars);

        // Supplier<T>: receives nothing and returns T
        showSupplierExample();

        // BiFunction<T, U, R>: receives two values and returns one result
        showBiFunctionExample();

        // BiConsumer<T, U>: receives two values and returns nothing
        showBiConsumerExample();

        // UnaryOperator<T>: receives T and returns the same type T
        showUnaryOperatorExample();

        // Functional interface composition
        showCompositionExample(cars);

        // Custom functional interface
        showCustomFunctionalInterfaceExample(cars);
    }

    static void showPredicateExample(List<Car> cars) {
        final Predicate<Car> isAvailable = Car::isAvailable;

        final Predicate<Car> isExpensive =
                car -> car.getPrice()
                        .compareTo(new BigDecimal("300000.00")) > 0;

        final List<Car> availableAndExpensiveCars = cars.stream()
                .filter(isAvailable.and(isExpensive))
                .toList();

        log.info(
                "Available and expensive cars: {}",
                availableAndExpensiveCars
        );
    }

    static void showFunctionExample(List<Car> cars) {
        final Function<Car, String> getFullName =
                car -> car.getBrand() + " " + car.getModel();

        final List<String> carNames = cars.stream()
                .map(getFullName)
                .toList();

        log.info("Car names: {}", carNames);
    }

    static void showConsumerExample(List<Car> cars) {
        final Consumer<Car> logCar =
                car -> log.info("Car: {} {}", car.getBrand(), car.getModel());

        cars.stream()
                .limit(3)
                .forEach(logCar);
    }

    static void showSupplierExample() {
        final Supplier<Car> defaultCarSupplier =
                FunctionalInterfacesExample::createDefaultCar;

        final Car defaultCar = defaultCarSupplier.get();

        log.info("Default car: {}", defaultCar);
    }

    static void showBiFunctionExample() {
        final BiFunction<BigDecimal, BigDecimal, BigDecimal> addPrices =
                BigDecimal::add;

        final BigDecimal total = addPrices.apply(
                new BigDecimal("145000.00"),
                new BigDecimal("138000.00")
        );

        log.info("Total price: {}", total);
    }

    static void showBiConsumerExample() {
        final BiConsumer<String, Car> logCarByLabel =
                (label, car) -> log.info("{}: {}", label, car);

        logCarByLabel.accept(
                "Selected car",
                createCarList().getFirst()
        );
    }

    static void showUnaryOperatorExample() {
        final UnaryOperator<String> normalizeBrand =
                brand -> brand.trim().toUpperCase();

        final String normalizedBrand =
                normalizeBrand.apply("  Toyota  ");

        log.info("Normalized brand: {}", normalizedBrand);
    }

    static void showCompositionExample(List<Car> cars) {
        final Function<Car, String> getBrand = Car::getBrand;
        final Function<String, String> normalize =
                String::toUpperCase;

        final Function<Car, String> getNormalizedBrand =
                getBrand.andThen(normalize);

        final List<String> normalizedBrands = cars.stream()
                .map(getNormalizedBrand)
                .distinct()
                .sorted()
                .toList();

        log.info("Normalized brands: {}", normalizedBrands);
    }

    static void showCustomFunctionalInterfaceExample(List<Car> cars) {
        final CarFormatter formatter =
                car -> "%s %s - %s".formatted(
                        car.getBrand(),
                        car.getModel(),
                        car.getPrice()
                );

        final String formattedCar =
                formatter.format(cars.getFirst());

        log.info("Formatted car: {}", formattedCar);
    }

    static Car createDefaultCar() {
        return Car.builder()
                .id(0L)
                .brand("Unknown")
                .model("Unknown")
                .year(0)
                .price(BigDecimal.ZERO)
                .mileage(0)
                .horsepower(0)
                .available(false)
                .build();
    }

    @FunctionalInterface
    interface CarFormatter {

        String format(Car car);
    }
}