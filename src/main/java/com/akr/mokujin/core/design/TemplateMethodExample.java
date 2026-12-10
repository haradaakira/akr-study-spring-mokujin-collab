package com.akr.mokujin.core.design;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class TemplateMethodExample {

    public static void example() {
        log.info("--- RUNNING TEMPLATE METHOD EXAMPLES ---");

        // Executes the same payment flow with different implementations.
        showDifferentImplementations();

        // Demonstrates that the main algorithm remains defined by the parent class.
        showFixedProcessingFlow();

        // Demonstrates an optional hook that subclasses can override.
        showOptionalHook();
    }

    static void showDifferentImplementations() {
        final PaymentProcessor creditCard = new CreditCardProcessor();
        final PaymentProcessor payId = new PayIdProcessor();

        creditCard.process(new BigDecimal("150.00"));
        payId.process(new BigDecimal("200.00"));
    }

    static void showFixedProcessingFlow() {
        final PaymentProcessor processor = new CreditCardProcessor();

        processor.process(new BigDecimal("300.00"));
    }

    static void showOptionalHook() {
        final PaymentProcessor processor = new PayIdProcessor();

        processor.process(new BigDecimal("100.00"));
    }

    static abstract class PaymentProcessor {

        // Template Method: defines the fixed sequence of the algorithm.
        final void process(BigDecimal amount) {
            validate(amount);
            authorize(amount);
            execute(amount);
            notifyCustomer(amount);
        }

        void validate(BigDecimal amount) {
            if (amount == null || amount.signum() <= 0) {
                throw new IllegalArgumentException("Amount must be greater than zero");
            }

            log.info("Payment validated: {}", amount);
        }

        abstract void authorize(BigDecimal amount);

        abstract void execute(BigDecimal amount);

        // Optional hook with a default implementation.
        void notifyCustomer(BigDecimal amount) {
            log.info("Payment notification sent");
        }
    }

    static class CreditCardProcessor extends PaymentProcessor {

        @Override
        void authorize(BigDecimal amount) {
            log.info("Authorizing credit card");
        }

        @Override
        void execute(BigDecimal amount) {
            log.info("Processing credit card payment: {}", amount);
        }
    }

    static class PayIdProcessor extends PaymentProcessor {

        @Override
        void authorize(BigDecimal amount) {
            log.info("Validating PayID");
        }

        @Override
        void execute(BigDecimal amount) {
            log.info("Processing PayID payment: {}", amount);
        }

        @Override
        void notifyCustomer(BigDecimal amount) {
            log.info("PayID confirmation sent for: {}", amount);
        }
    }
}