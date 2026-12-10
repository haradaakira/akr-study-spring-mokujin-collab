package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class WrapperTypesExample {

    public static void example() {
        log.info("--- RUNNING WRAPPER TYPES EXAMPLES ---");

        // Demonstrates the wrapper class associated with each primitive type.
        showPrimitiveAndWrapperTypes();

        // Demonstrates automatic conversion between primitives and wrappers.
        showAutoboxingAndUnboxing();

        // Converts strings into primitive and wrapper values.
        showParsingAndConversion();

        // Demonstrates the correct way to compare wrapper objects.
        showWrapperComparison();

        // Demonstrates useful constants and utility methods.
        showWrapperUtilities();

        // Demonstrates the risk of unboxing a null wrapper.
        showNullHandling();

        // Demonstrates handling an invalid numeric value.
        showInvalidParsing();
    }

    static void showPrimitiveAndWrapperTypes() {
        final int primitiveNumber = 10;
        final Integer wrapperNumber = Integer.valueOf(10);

        final double primitivePrice = 99.90;
        final Double wrapperPrice = Double.valueOf(99.90);

        final boolean primitiveActive = true;
        final Boolean wrapperActive = Boolean.TRUE;

        final char primitiveGrade = 'A';
        final Character wrapperGrade = Character.valueOf('A');

        log.info("Primitive int: {}", primitiveNumber);
        log.info("Integer wrapper: {}", wrapperNumber);
        log.info("Primitive double: {}", primitivePrice);
        log.info("Double wrapper: {}", wrapperPrice);
        log.info("Primitive boolean: {}", primitiveActive);
        log.info("Boolean wrapper: {}", wrapperActive);
        log.info("Primitive char: {}", primitiveGrade);
        log.info("Character wrapper: {}", wrapperGrade);
    }

    static void showAutoboxingAndUnboxing() {
        // Autoboxing: int is automatically converted into Integer.
        final Integer boxedNumber = 20;

        // Unboxing: Integer is automatically converted into int.
        final int unboxedNumber = boxedNumber;

        log.info("Boxed number: {}", boxedNumber);
        log.info("Unboxed number: {}", unboxedNumber);
    }

    static void showParsingAndConversion() {
        final int parsedInteger = Integer.parseInt("100");
        final Integer integerObject = Integer.valueOf("200");

        final double parsedDouble = Double.parseDouble("49.90");
        final boolean parsedBoolean = Boolean.parseBoolean("true");

        final String numberAsText = Integer.toString(300);

        log.info("Parsed integer: {}", parsedInteger);
        log.info("Integer object: {}", integerObject);
        log.info("Parsed double: {}", parsedDouble);
        log.info("Parsed boolean: {}", parsedBoolean);
        log.info("Number converted to String: {}", numberAsText);
    }

    static void showWrapperComparison() {
        final Integer first = 100;
        final Integer second = 100;
        final Integer third = Integer.valueOf(100);

        log.info("Comparison using ==: {}", first == second);
        log.info("Comparison using equals(): {}", first.equals(third));
        log.info("Comparison using compareTo(): {}", first.compareTo(second));
        log.info("Comparison using Integer.compare(): {}",
                Integer.compare(first, second));
    }

    static void showWrapperUtilities() {
        log.info("Maximum integer value: {}", Integer.MAX_VALUE);
        log.info("Minimum integer value: {}", Integer.MIN_VALUE);
        log.info("Integer size in bits: {}", Integer.SIZE);
        log.info("Integer size in bytes: {}", Integer.BYTES);

        log.info("Maximum of 10 and 20: {}", Integer.max(10, 20));
        log.info("Minimum of 10 and 20: {}", Integer.min(10, 20));
        log.info("Sum of 10 and 20: {}", Integer.sum(10, 20));

        log.info("Is '7' a digit: {}", Character.isDigit('7'));
        log.info("Is 'J' a letter: {}", Character.isLetter('J'));
        log.info("Uppercase: {}", Character.toUpperCase('j'));
    }

    static void showNullHandling() {
        final Integer nullableNumber = null;

        if (nullableNumber != null) {
            final int number = nullableNumber;
            log.info("Unboxed number: {}", number);
        } else {
            log.info("The wrapper cannot be unboxed because it is null");
        }
    }

    static void showInvalidParsing() {
        final String value = "not-a-number";

        try {
            final int number = Integer.parseInt(value);
            log.info("Parsed number: {}", number);
        } catch (NumberFormatException exception) {
            log.warn("'{}' is not a valid integer", value);
        }
    }
}