package com.akr.mokujin.core.stdlib;

import com.akr.mokujin.entities.Car;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import static com.akr.mokujin.entities.Car.createCarList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class CollectionsExample {

    public static void example() {
        log.info("--- RUNNING COLLECTIONS EXAMPLES ---");

        final List<Car> cars = createCarList();

        // List preserves insertion order and accepts duplicates
        showListExample(cars);

        // ArrayList is a mutable List implementation
        showArrayListExample(cars);

        // HashSet stores unique values without guaranteed iteration order
        showHashSetExample(cars);

        // LinkedHashSet stores unique values preserving insertion order
        showLinkedHashSetExample(cars);

        // TreeSet stores unique values using natural ordering
        showTreeSetExample(cars);

        // HashMap provides key-value lookup without guaranteed iteration order
        showHashMapExample(cars);

        // LinkedHashMap preserves key insertion order
        showLinkedHashMapExample(cars);

        // TreeMap sorts entries by key
        showTreeMapExample(cars);

        // Queue processes elements using FIFO
        showQueueExample(cars);

        // Comparator provides custom ordering
        showComparatorExample(cars);

        // HashSet uses equals and hashCode to identify duplicates
        showEqualityExample(cars);
    }

    static void showListExample(List<Car> cars) {
        final Car firstCar = cars.getFirst();
        final Car lastCar = cars.getLast();

        log.info("First car: {}", firstCar);
        log.info("Last car: {}", lastCar);
        log.info("Car count: {}", cars.size());
        log.info("Contains first car: {}", cars.contains(firstCar));
    }

    static void showArrayListExample(List<Car> cars) {
        final List<Car> mutableCars = new ArrayList<>(cars);

        mutableCars.add(cars.getFirst());
        final Car removedCar = mutableCars.removeLast();

        log.info("Removed last car: {}", removedCar);
        log.info("Mutable car count: {}", mutableCars.size());
    }

    static void showHashSetExample(List<Car> cars) {
        final Set<String> brands = new HashSet<>();

        cars.forEach(car -> brands.add(car.getBrand()));

        log.info("HashSet brands (order not guaranteed): {}", brands);
    }

    static void showLinkedHashSetExample(List<Car> cars) {
        final Set<String> brands = new LinkedHashSet<>();

        cars.forEach(car -> brands.add(car.getBrand()));

        log.info("LinkedHashSet brands (insertion order): {}", brands);
    }

    static void showTreeSetExample(List<Car> cars) {
        final Set<String> sortedBrands = new TreeSet<>();

        cars.forEach(car -> sortedBrands.add(car.getBrand()));

        log.info("TreeSet brands (natural order): {}", sortedBrands);
    }

    static void showHashMapExample(List<Car> cars) {
        final Map<Long, Car> carsById = new HashMap<>();

        cars.forEach(car -> carsById.put(car.getId(), car));

        final Car car = carsById.get(10L);

        log.info("Car with ID 10: {}", car);
        log.info("Contains ID 20: {}", carsById.containsKey(20L));
        log.info("Contains car: {}", carsById.containsValue(car));
    }

    static void showLinkedHashMapExample(List<Car> cars) {
        final Map<Long, String> modelsById = new LinkedHashMap<>();

        cars.forEach(car ->
                modelsById.put(car.getId(), car.getModel())
        );

        modelsById.forEach((id, model) ->
                log.info("ID: {}, model: {}", id, model)
        );
    }

    static void showTreeMapExample(List<Car> cars) {
        final TreeMap<Long, Car> sortedCarsById = new TreeMap<>();

        cars.forEach(car ->
                sortedCarsById.put(car.getId(), car)
        );

        log.info("First entry: {}", sortedCarsById.firstEntry());
        log.info("Last entry: {}", sortedCarsById.lastEntry());
    }

    static void showQueueExample(List<Car> cars) {
        final Queue<Car> carQueue = new ArrayDeque<>(cars);

        final Car nextCar = carQueue.peek();
        final Car processedCar = carQueue.poll();

        log.info("Next car without removal: {}", nextCar);
        log.info("Processed and removed car: {}", processedCar);
        log.info("Next car after processing: {}", carQueue.peek());
        log.info("Remaining cars: {}", carQueue.size());
    }

    static void showComparatorExample(List<Car> cars) {
        final List<Car> sortedCars = new ArrayList<>(cars);

        sortedCars.sort(
                Comparator.comparing(Car::getBrand)
                        .thenComparing(Car::getModel)
        );

        sortedCars.forEach(car ->
                log.info("{} {}", car.getBrand(), car.getModel())
        );
    }

    static void showEqualityExample(List<Car> cars) {
        final Car firstCar = cars.getFirst();

        final Car equivalentCar = new Car(
                firstCar.getId(),
                firstCar.getBrand(),
                firstCar.getModel(),
                firstCar.getYear(),
                firstCar.getPrice(),
                firstCar.getMileage(),
                firstCar.getFuelType(),
                firstCar.getTransmission(),
                firstCar.getColor(),
                firstCar.getHorsepower(),
                firstCar.isAvailable()
        );

        final Set<Car> uniqueCars = new HashSet<>();

        uniqueCars.add(firstCar);
        uniqueCars.add(equivalentCar);

        log.info("Cars are equal: {}", firstCar.equals(equivalentCar));
        log.info(
                "Set size after adding equivalent cars: {}",
                uniqueCars.size()
        );
    }
}