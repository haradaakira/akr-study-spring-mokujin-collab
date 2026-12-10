package com.akr.mokujin.core.java;

import com.akr.mokujin.entities.Car;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.akr.mokujin.entities.Car.createCarList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class GenericsExample {

    public static void example() {
        log.info("--- RUNNING GENERICS EXAMPLES ---");

        final List<Car> cars = createCarList();

        // Generic class with T
        showGenericBoxExample(cars);

        // Two generic types: K and V
        showGenericPairExample(cars);

        // Generic method with <T>
        showGenericMethodExample(cars);

        // Unbounded wildcard: List<?>
        showWildcardExample(cars);

        // Upper-bounded wildcard: List<? extends Number>
        showExtendsExample();

        // Lower-bounded wildcard: List<? super Integer>
        showSuperExample();

        // Combination of T with extends
        showGenericCopyExample(cars);
    }

    static void showGenericBoxExample(List<Car> cars) {
        final Box<Car> carBox = new Box<>(cars.getFirst());
        final Box<String> stringBox = new Box<>("Generic value");

        log.info("Car from box: {}", carBox.getValue());
        log.info("String from box: {}", stringBox.getValue());
    }

    static void showGenericPairExample(List<Car> cars) {
        final Car car = cars.getFirst();

        final Pair<Long, Car> pair = new Pair<>(
                car.getId(),
                car
        );

        log.info(
                "Pair: key={}, value={}",
                pair.getKey(),
                pair.getValue()
        );
    }

    static void showGenericMethodExample(List<Car> cars) {
        final Car firstCar = getFirst(cars)
                .orElseThrow(() ->
                        new IllegalStateException("Car list is empty")
                );

        final String firstBrand = getFirst(
                List.of("Toyota", "Honda", "Ford")
        ).orElse("Unknown");

        log.info("First car: {}", firstCar);
        log.info("First brand: {}", firstBrand);
    }

    static void showWildcardExample(List<Car> cars) {
        printItems(cars);
        printItems(List.of("Java", "Spring", "Docker"));
        printItems(List.of(10, 20, 30));
    }

    static void showExtendsExample() {
        final List<Integer> integerNumbers = List.of(10, 20, 30);
        final List<Double> doubleNumbers = List.of(10.5, 20.5, 30.5);

        final double integerTotal = sumNumbers(integerNumbers);
        final double doubleTotal = sumNumbers(doubleNumbers);

        log.info("Integer total: {}", integerTotal);
        log.info("Double total: {}", doubleTotal);
    }

    static void showSuperExample() {
        final List<Number> numbers = new ArrayList<>();

        addIntegers(numbers);

        log.info("Numbers: {}", numbers);
    }

    static void showGenericCopyExample(List<Car> cars) {
        final List<Car> copiedCars = copyItems(cars);

        log.info("Copied cars: {}", copiedCars.size());
    }

    static <T> Optional<T> getFirst(List<T> items) {
        if (items == null || items.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(items.getFirst());
    }

    static void printItems(List<?> items) {
        items.forEach(item ->
                log.info("Item: {}", item)
        );
    }

    static double sumNumbers(List<? extends Number> numbers) {
        return numbers.stream()
                .mapToDouble(Number::doubleValue)
                .sum();
    }

    static void addIntegers(List<? super Integer> numbers) {
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
    }

    static <T> List<T> copyItems(List<? extends T> source) {
        return new ArrayList<>(source);
    }

    static class Box<T> {

        private final T value;

        Box(T value) {
            this.value = value;
        }

        T getValue() {
            return value;
        }
    }

    static class Pair<K, V> {

        private final K key;
        private final V value;

        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        K getKey() {
            return key;
        }

        V getValue() {
            return value;
        }
    }
}