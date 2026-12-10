package com.akr.mokujin.core.stdlib;

import com.akr.mokujin.entities.Car;
import com.akr.mokujin.enums.FuelType;
import com.akr.mokujin.enums.Transmission;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.akr.mokujin.entities.Car.createCarList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class StreamExample {

    public static void example() {
        log.info("--- RUNNING STREAM EXAMPLES ---");

        final List<Car> cars = createCarList();

        // map + distinct + sorted: extracts unique brands in alphabetical order.
        log.info("Distinct brands: {}", getDistinctBrands(cars));

        // filter: keeps only available cars.
        log.info("Available cars: {}", getAvailableCars(cars).size());

        // anyMatch: checks whether at least one electric car exists.
        log.info("Has electric car: {}", hasElectricCar(cars));

        // allMatch: checks whether every car has automatic transmission.
        log.info("Are all cars automatic: {}", areAllCarsAutomatic(cars));

        // noneMatch: checks whether no car is below the minimum price.
        log.info("Has no car below R$100000: {}",
                hasNoCarBelowPrice(cars, new BigDecimal("100000")));

        // filter + findFirst: finds a car by id.
        log.info("Car found by id: {}", findCarById(cars, 1L));

        // sorted + Comparator: orders cars by brand and model.
        log.info("Cars ordered by brand and model: {}",
                orderByBrandAndModel(cars));

        // max: returns the most expensive car.
        log.info("Most expensive car: {}", findMostExpensiveCar(cars));

        // map + reduce: sums all car prices.
        log.info("Total price: {}", calculateTotalPrice(cars));

        // mapToInt + summaryStatistics: calculates statistics for horsepower.
        log.info("Horsepower statistics: {}",
                getHorsepowerStatistics(cars));

        // groupingBy: groups cars by brand.
        groupCarsByBrand(cars).forEach((brand, brandCars) ->
                log.info("{} -> {} car(s)", brand, brandCars.size()));

        // groupingBy + counting: counts cars by fuel type.
        countCarsByFuelType(cars).forEach((fuelType, total) ->
                log.info("{} -> {} car(s)", fuelType, total));

        // partitioningBy: splits cars into available and unavailable.
        partitionCarsByAvailability(cars).forEach((available, availableCars) ->
                log.info("{} -> {} car(s)", available, availableCars.size()));

        // toMap: maps each car using its id as the key.
        mapCarsById(cars).forEach((id, car) ->
                log.info("{} -> {} {}", id, car.getBrand(), car.getModel()));

        // toMap + merge function: keeps the first car for each brand.
        mapFirstCarByBrand(cars).forEach((brand, car) ->
                log.info("{} -> {}", brand, car.getModel()));

        // groupingBy + mapping: groups only the models by fuel type.
        groupModelsByFuelType(cars).forEach((fuelType, models) ->
                log.info("{} -> {}", fuelType, models));

        // groupingBy + reducing: sums prices by fuel type.
        calculateTotalPriceByFuelType(cars).forEach((fuelType, totalPrice) ->
                log.info("{} -> {}", fuelType, totalPrice));

        // filter + sorted: finds available cars above 250 HP.
        log.info("Available cars above 250 HP: {}",
                findAvailableCarsAboveHorsepower(cars, 250));
    }

    static List<String> getDistinctBrands(List<Car> cars) {
        return cars.stream()
                .map(Car::getBrand)
                .distinct()
                .sorted()
                .toList();
    }

    static List<Car> getAvailableCars(List<Car> cars) {
        return cars.stream()
                .filter(Car::isAvailable)
                .toList();
    }

    static boolean hasElectricCar(List<Car> cars) {
        return cars.stream()
                .anyMatch(car -> car.getFuelType() == FuelType.ELECTRIC);
    }

    static boolean areAllCarsAutomatic(List<Car> cars) {
        return cars.stream()
                .allMatch(car -> car.getTransmission() == Transmission.AUTOMATIC);
    }

    static boolean hasNoCarBelowPrice(List<Car> cars, BigDecimal minimumPrice) {
        return cars.stream()
                .noneMatch(car -> car.getPrice().compareTo(minimumPrice) < 0);
    }

    static Car findCarById(List<Car> cars, Long id) {
        return cars.stream()
                .filter(car -> car.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Car not found: " + id)
                );
    }

    static List<Car> orderByBrandAndModel(List<Car> cars) {
        return cars.stream()
                .sorted(
                        Comparator.comparing(Car::getBrand)
                                .thenComparing(Car::getModel)
                )
                .toList();
    }

    static Car findMostExpensiveCar(List<Car> cars) {
        return cars.stream()
                .max(Comparator.comparing(Car::getPrice))
                .orElseThrow(() ->
                        new IllegalStateException("Car list is empty")
                );
    }

    static BigDecimal calculateTotalPrice(List<Car> cars) {
        return cars.stream()
                .map(Car::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    static IntSummaryStatistics getHorsepowerStatistics(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getHorsepower)
                .summaryStatistics();
    }

    static Map<String, List<Car>> groupCarsByBrand(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getBrand));
    }

    static Map<FuelType, Long> countCarsByFuelType(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.groupingBy(
                        Car::getFuelType,
                        Collectors.counting()
                ));
    }

    static Map<Boolean, List<Car>> partitionCarsByAvailability(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.partitioningBy(Car::isAvailable));
    }

    static Map<Long, Car> mapCarsById(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.toMap(
                        Car::getId,
                        Function.identity()
                ));
    }

    static Map<String, Car> mapFirstCarByBrand(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.toMap(
                        Car::getBrand,
                        Function.identity(),
                        (existingCar, ignoredCar) -> existingCar
                ));
    }

    static Map<FuelType, List<String>> groupModelsByFuelType(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.groupingBy(
                        Car::getFuelType,
                        Collectors.mapping(
                                Car::getModel,
                                Collectors.toList()
                        )
                ));
    }

    static Map<FuelType, BigDecimal> calculateTotalPriceByFuelType(List<Car> cars) {
        return cars.stream()
                .collect(Collectors.groupingBy(
                        Car::getFuelType,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Car::getPrice,
                                BigDecimal::add
                        )
                ));
    }

    static List<Car> findAvailableCarsAboveHorsepower(
            List<Car> cars,
            int minimumHorsepower
    ) {
        return cars.stream()
                .filter(Car::isAvailable)
                .filter(car -> car.getHorsepower() >= minimumHorsepower)
                .sorted(Comparator.comparing(Car::getHorsepower).reversed())
                .toList();
    }

}