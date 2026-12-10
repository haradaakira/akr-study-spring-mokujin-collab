package com.akr.mokujin.core.oop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class CompositionExample {

    public static void example() {
        log.info("--- RUNNING COMPOSITION EXAMPLES ---");

        final Engine engine = new Engine("V6", 300);
        final Car car = new Car("Toyota", "Supra", engine);

        // Car contains an Engine instead of inheriting from Engine.
        showComposition(car);

        // Car delegates engine-related behavior to the composed object.
        showDelegation(car);
    }

    static void showComposition(Car car) {
        log.info("Car: {}", car.getDescription());
        log.info("Engine: {}", car.getEngine().getDescription());
    }

    static void showDelegation(Car car) {
        car.start();
    }

    static class Car {

        private final String brand;
        private final String model;
        private final Engine engine;

        Car(String brand, String model, Engine engine) {
            this.brand = brand;
            this.model = model;
            this.engine = engine;
        }

        void start() {
            engine.start();
            log.info("{} {} is ready to drive", brand, model);
        }

        String getDescription() {
            return brand + " " + model;
        }

        Engine getEngine() {
            return engine;
        }
    }

    static class Engine {

        private final String type;
        private final int horsepower;

        Engine(String type, int horsepower) {
            this.type = type;
            this.horsepower = horsepower;
        }

        void start() {
            log.info("{} engine started", type);
        }

        String getDescription() {
            return type + " | " + horsepower + " HP";
        }
    }
}