package com.akr.mokujin.core.stdlib;

import com.akr.mokujin.entities.Car;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static com.akr.mokujin.entities.Car.createCarList;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class ReflectionExample {

    public static void example() {
        log.info("--- RUNNING REFLECTION EXAMPLES ---");

        final Car car = createCarList().getFirst();

        // Gets metadata about the class at runtime.
        showClassInformation(car);

        // Lists every field declared in the class.
        showDeclaredFields();

        // Lists every declared method.
        showDeclaredMethods();

        // Invokes a method dynamically.
        showMethodInvocation(car);

        // Reads and modifies a private field.
        showPrivateFieldAccess(car);
    }

    static void showClassInformation(Car car) {
        final Class<?> clazz = car.getClass();

        log.info("Class: {}", clazz.getSimpleName());
        log.info("Package: {}", clazz.getPackageName());
        log.info("Superclass: {}", clazz.getSuperclass().getSimpleName());
    }

    static void showDeclaredFields() {
        for (Field field : Car.class.getDeclaredFields()) {
            log.info("Field: {} ({})",
                    field.getName(),
                    field.getType().getSimpleName());
        }
    }

    static void showDeclaredMethods() {
        for (Method method : Car.class.getDeclaredMethods()) {
            log.info("Method: {}", method.getName());
        }
    }

    static void showMethodInvocation(Car car) {
        try {
            final Method method = Car.class.getMethod("getBrand");

            final String brand = (String) method.invoke(car);

            log.info("Brand from reflection: {}", brand);

        } catch (ReflectiveOperationException exception) {
            throw new RuntimeException(exception);
        }
    }

    static void showPrivateFieldAccess(Car car) {
        try {
            final Field field = Car.class.getDeclaredField("brand");

            field.setAccessible(true);

            log.info("Original brand: {}", field.get(car));

            field.set(car, "Reflection Brand");

            log.info("Updated brand: {}", car.getBrand());

        } catch (ReflectiveOperationException exception) {
            throw new RuntimeException(exception);
        }
    }
}