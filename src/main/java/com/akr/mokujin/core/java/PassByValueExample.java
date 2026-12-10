package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class PassByValueExample {

    public static void example() {
        log.info("--- RUNNING PASS BY VALUE EXAMPLES ---");

        // Primitive values are copied when passed to a method.
        showPrimitivePassByValue();

        // Object references are also passed by value.
        showObjectReferencePassByValue();

        // Reassigning the copied reference does not change the original reference.
        showReferenceReassignment();
    }

    static void showPrimitivePassByValue() {
        int number = 10;

        log.info("Before method: {}", number);

        changePrimitive(number);

        log.info("After method: {}", number);
    }

    static void changePrimitive(int number) {
        number = 99;

        log.info("Inside method: {}", number);
    }

    static void showObjectReferencePassByValue() {
        final MutableCounter counter = new MutableCounter(10);

        log.info("Before method: {}", counter.getValue());

        changeObjectState(counter);

        log.info("After method: {}", counter.getValue());
    }

    static void changeObjectState(MutableCounter counter) {
        counter.setValue(99);

        log.info("Inside method: {}", counter.getValue());
    }

    static void showReferenceReassignment() {
        final MutableCounter counter = new MutableCounter(10);

        log.info("Before reassignment: {}", counter.getValue());

        reassignReference(counter);

        log.info("After reassignment: {}", counter.getValue());
    }

    static void reassignReference(MutableCounter counter) {
        counter = new MutableCounter(99);

        log.info("Inside method after reassignment: {}", counter.getValue());
    }

    static class MutableCounter {

        private int value;

        MutableCounter(int value) {
            this.value = value;
        }

        int getValue() {
            return value;
        }

        void setValue(int value) {
            this.value = value;
        }
    }
}