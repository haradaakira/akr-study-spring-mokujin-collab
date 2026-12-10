package com.akr.mokujin.core.oop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class PolymorphismExample {

    public static void example() {
        final List<Vehicle> vehicles = List.of(
                new Car("Toyota", "Corolla"),
                new Motorcycle("Honda", "CB 500F"),
                new Truck("Volvo", "FH")
        );

        // The same parent type can reference different subclass objects.
        for (Vehicle vehicle : vehicles) {
            log.info("Vehicle: {}", vehicle.getDescription());

            // Runtime polymorphism chooses the correct overridden implementation.
            vehicle.move();
        }
    }

    static abstract class Vehicle {

        private final String brand;
        private final String model;

        Vehicle(String brand, String model) {
            this.brand = brand;
            this.model = model;
        }

        String getDescription() {
            return brand + " " + model;
        }

        abstract void move();
    }

    static final class Car extends Vehicle {

        Car(String brand, String model) {
            super(brand, model);
        }

        @Override
        void move() {
            log.info("Car is driving on the road");
        }
    }

    static final class Motorcycle extends Vehicle {

        Motorcycle(String brand, String model) {
            super(brand, model);
        }

        @Override
        void move() {
            log.info("Motorcycle is riding on the road");
        }
    }

    static final class Truck extends Vehicle {

        Truck(String brand, String model) {
            super(brand, model);
        }

        @Override
        void move() {
            log.info("Truck is transporting cargo");
        }
    }
}