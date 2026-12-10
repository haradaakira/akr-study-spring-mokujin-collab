package com.akr.mokujin.core.oop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class AbstractionExample {

    public static void example() {
        final Payment creditCardPayment = new CreditCardPayment();
        final Payment payIdPayment = new PayIdPayment();

        // The caller depends on the abstraction, not on concrete implementations.
        processPayment(creditCardPayment, 250.00);
        processPayment(payIdPayment, 120.00);
    }

    static void processPayment(Payment payment, double amount) {
        // The implementation details are hidden behind the Payment contract.
        payment.validate(amount);
        payment.pay(amount);
    }

    interface Payment {

        void pay(double amount);

        default void validate(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be greater than zero");
            }
        }
    }

    static final class CreditCardPayment implements Payment {

        @Override
        public void pay(double amount) {
            log.info("Paid {} using credit card", amount);
        }
    }

    static final class PayIdPayment implements Payment {

        @Override
        public void pay(double amount) {
            log.info("Paid {} using PayID", amount);
        }
    }
}