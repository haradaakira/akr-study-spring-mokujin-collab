package com.akr.mokujin.core.design;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class FactoryPatternExample {

    public static void example() {
        log.info("--- RUNNING FACTORY PATTERN EXAMPLES ---");

        // Creates objects without exposing the concrete implementation to the caller.
        showFactoryCreation();

        // Demonstrates that different implementations share the same abstraction.
        showDifferentImplementations();

        // Demonstrates handling an unsupported type.
        showUnsupportedType();
    }

    static void showFactoryCreation() {
        final PaymentProcessor processor = PaymentProcessorFactory.create(PaymentType.PAY_ID);

        processor.process(new BigDecimal("150.00"));
    }

    static void showDifferentImplementations() {
        for (PaymentType type : PaymentType.values()) {
            final PaymentProcessor processor = PaymentProcessorFactory.create(type);

            log.info("Created processor: {}", processor.getClass().getSimpleName());
            processor.process(new BigDecimal("100.00"));
        }
    }

    static void showUnsupportedType() {
        try {
            PaymentProcessorFactory.create(null);
        } catch (IllegalArgumentException exception) {
            log.warn("Factory rejected creation: {}", exception.getMessage());
        }
    }

    enum PaymentType {
        CREDIT_CARD,
        PAY_ID,
        BANK_TRANSFER
    }

    interface PaymentProcessor {

        void process(BigDecimal amount);
    }

    static class CreditCardProcessor implements PaymentProcessor {

        @Override
        public void process(BigDecimal amount) {
            log.info("Processing credit card payment: {}", amount);
        }
    }

    static class PayIdProcessor implements PaymentProcessor {

        @Override
        public void process(BigDecimal amount) {
            log.info("Processing PayID payment: {}", amount);
        }
    }

    static class BankTransferProcessor implements PaymentProcessor {

        @Override
        public void process(BigDecimal amount) {
            log.info("Processing bank transfer: {}", amount);
        }
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    static class PaymentProcessorFactory {

        static PaymentProcessor create(PaymentType type) {
            if (type == null) {
                throw new IllegalArgumentException("Payment type cannot be null");
            }

            return switch (type) {
                case CREDIT_CARD -> new CreditCardProcessor();
                case PAY_ID -> new PayIdProcessor();
                case BANK_TRANSFER -> new BankTransferProcessor();
            };
        }
    }
}