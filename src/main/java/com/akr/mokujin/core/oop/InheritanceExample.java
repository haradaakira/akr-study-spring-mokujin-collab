package com.akr.mokujin.core.oop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class InheritanceExample {

    public static void example() {
        final Car car = new Car("Toyota", "Corolla", 4);
        final Motorcycle motorcycle = new Motorcycle("Honda", "CB 500F", 471);

        // Subclasses inherit common state and behavior from Vehicle.
        car.start();
        motorcycle.start();

        // Each subclass adds its own specific state.
        log.info("Car doors: {}", car.getNumberOfDoors());
        log.info("Motorcycle engine: {} cc", motorcycle.getEngineDisplacement());

        // Each subclass overrides inherited behavior.
        log.info("Car: {}", car.getDescription());
        log.info("Motorcycle: {}", motorcycle.getDescription());
    }

    static class Vehicle {

        private final String brand;
        private final String model;

        Vehicle(String brand, String model) {
            if (brand == null || brand.isBlank()) {
                throw new IllegalArgumentException("Brand cannot be blank");
            }

            if (model == null || model.isBlank()) {
                throw new IllegalArgumentException("Model cannot be blank");
            }

            this.brand = brand;
            this.model = model;
        }

        String getBrand() {
            return brand;
        }

        String getModel() {
            return model;
        }

        void start() {
            log.info("{} {} started", brand, model);
        }

        String getDescription() {
            return brand + " " + model;
        }
    }

    static final class Car extends Vehicle {

        private final int numberOfDoors;

        Car(String brand, String model, int numberOfDoors) {
            super(brand, model);

            if (numberOfDoors <= 0) {
                throw new IllegalArgumentException("Number of doors must be greater than zero");
            }

            this.numberOfDoors = numberOfDoors;
        }

        int getNumberOfDoors() {
            return numberOfDoors;
        }

        @Override
        String getDescription() {
            return super.getDescription() + " | Doors: " + numberOfDoors;
        }
    }

    static final class Motorcycle extends Vehicle {

        private final int engineDisplacement;

        Motorcycle(String brand, String model, int engineDisplacement) {
            super(brand, model);

            if (engineDisplacement <= 0) {
                throw new IllegalArgumentException("Engine displacement must be greater than zero");
            }

            this.engineDisplacement = engineDisplacement;
        }

        int getEngineDisplacement() {
            return engineDisplacement;
        }

        @Override
        String getDescription() {
            return super.getDescription() + " | Engine: " + engineDisplacement + " cc";
        }
    }
}