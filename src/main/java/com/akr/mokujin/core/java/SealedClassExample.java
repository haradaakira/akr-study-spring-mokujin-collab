package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class SealedClassExample {

    public static void example() {
        final Payment creditCard = new CreditCardPayment();
        final Payment payId = new PayIdPayment();
        final Payment bankTransfer = new BankTransferPayment();

        // Only explicitly permitted classes can extend Payment.
        processPayment(creditCard);
        processPayment(payId);
        processPayment(bankTransfer);
    }

    static void processPayment(Payment payment) {
        log.info("Processing: {}", payment.getType());
    }

    sealed static abstract class Payment
            permits CreditCardPayment, PayIdPayment, BankTransferPayment {

        abstract String getType();
    }

    static final class CreditCardPayment extends Payment {

        @Override
        String getType() {
            return "Credit Card";
        }
    }

    static final class PayIdPayment extends Payment {

        @Override
        String getType() {
            return "PayID";
        }
    }

    static non-sealed class BankTransferPayment extends Payment {

        @Override
        String getType() {
            return "Bank Transfer";
        }
    }

    static final class InternationalTransferPayment extends BankTransferPayment {

        @Override
        String getType() {
            return "International Bank Transfer";
        }
    }
}