package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class JavaCoreFundamentalsExample {

    public static void example() {
        log.info("--- RUNNING JAVA CORE EXAMPLES ---");

        // Demonstrates Java primitive types and reference types.
        showVariablesAndDataTypes();

        // Demonstrates arithmetic, comparison, logical, and assignment operators.
        showOperators();

        // Demonstrates conditional statements and loops.
        showControlFlow();

        // Demonstrates method declaration, invocation, parameters, and return values.
        showMethods();

        // Demonstrates array declaration, initialization, and iteration.
        showArrays();

        // Demonstrates object instantiation and member access.
        showClassesAndObjects();

        // Demonstrates object creation using constructors.
        showConstructors();

        // Demonstrates the four Java access levels.
        showAccessModifiers();
    }

    static void showVariablesAndDataTypes() {
        int age = 18;
        double salary = 5000.00;
        boolean active = true;
        char grade = 'A';
        String name = "John Doe";

        log.info(
                "Age: {}, Salary: {}, Active: {}, Grade: {}, Name: {}",
                age,
                salary,
                active,
                grade,
                name
        );
    }

    static void showOperators() {
        int a = 10;
        int b = 5;

        log.info("Addition: {}", a + b);
        log.info("Subtraction: {}", a - b);
        log.info("Multiplication: {}", a * b);
        log.info("Division: {}", a / b);
        log.info("Greater than: {}", a > b);
        log.info("Logical AND: {}", a > b && b > 0);
    }

    static void showControlFlow() {
        int score = 80;

        if (score >= 70) {
            log.info("Approved");
        } else {
            log.info("Failed");
        }

        for (int i = 1; i <= 3; i++) {
            log.info("Iteration {}", i);
        }
    }

    static void showMethods() {
        log.info("10 + 20 = {}", sum(10, 20));
    }

    static int sum(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    static void showArrays() {
        String[] brands = {
                "Toyota",
                "Honda",
                "BMW"
        };

        for (String brand : brands) {
            log.info("Brand: {}", brand);
        }
    }

    static void showClassesAndObjects() {
        final Person person = new Person();

        person.name = "John";

        log.info("Person name: {}", person.name);
    }

    static void showConstructors() {
        final Person person = new Person("John");

        log.info("Person created: {}", person.name);
    }

    static void showAccessModifiers() {
        log.info("public");
        log.info("protected");
        log.info("package-private");
        log.info("private");
    }

    static class Person {

        String name;

        Person() {
        }

        Person(String name) {
            this.name = name;
        }
    }
}