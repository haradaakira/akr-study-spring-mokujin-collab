package com.akr.mokujin.core.design;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class StrategyPatternExample {

    public static void example() {
        log.info("--- RUNNING STRATEGY PATTERN EXAMPLES ---");

        // Executes the same operation using different payment strategies.
        showDifferentStrategies();

        // Demonstrates changing the strategy at runtime.
        showRuntimeStrategyChange();

        // Demonstrates a strategy using a lambda expression.
        showLambdaStrategy();
    }

    static void showDifferentStrategies() {
        final PaymentService service = new PaymentService();

        service.setStrategy(new CreditCardStrategy());
        service.pay(new BigDecimal("150.00"));

        service.setStrategy(new PayIdStrategy());
        service.pay(new BigDecimal("200.00"));

        service.setStrategy(new BankTransferStrategy());
        service.pay(new BigDecimal("300.00"));
    }

    static void showRuntimeStrategyChange() {
        final PaymentService service = new PaymentService();

        service.setStrategy(new PayIdStrategy());
        service.pay(new BigDecimal("100.00"));

        service.setStrategy(new CreditCardStrategy());
        service.pay(new BigDecimal("100.00"));
    }

    static void showLambdaStrategy() {
        final PaymentService service = new PaymentService();

        service.setStrategy(amount ->
                log.info("Processing custom payment: {}", amount)
        );

        service.pay(new BigDecimal("50.00"));
    }

    @FunctionalInterface
    interface PaymentStrategy {

        void pay(BigDecimal amount);
    }

    static class CreditCardStrategy implements PaymentStrategy {

        @Override
        public void pay(BigDecimal amount) {
            log.info("Processing credit card payment: {}", amount);
        }
    }

    static class PayIdStrategy implements PaymentStrategy {

        @Override
        public void pay(BigDecimal amount) {
            log.info("Processing PayID payment: {}", amount);
        }
    }

    static class BankTransferStrategy implements PaymentStrategy {

        @Override
        public void pay(BigDecimal amount) {
            log.info("Processing bank transfer: {}", amount);
        }
    }

    static class PaymentService {

        private PaymentStrategy strategy;

        void setStrategy(PaymentStrategy strategy) {
            this.strategy = strategy;
        }

        void pay(BigDecimal amount) {
            if (strategy == null) {
                throw new IllegalStateException("Payment strategy must be configured");
            }

            strategy.pay(amount);
        }
    }
}