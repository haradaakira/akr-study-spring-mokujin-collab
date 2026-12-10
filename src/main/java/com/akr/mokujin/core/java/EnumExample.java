package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class EnumExample {

    public static void example() {
        final PaymentStatus status = PaymentStatus.APPROVED;

        // Accesses enum constants and their associated data.
        log.info("Status: {}", status);
        log.info("Description: {}", status.getDescription());
        log.info("Successful: {}", status.isSuccessful());

        // Retrieves an enum constant from its name.
        final PaymentStatus parsed = PaymentStatus.valueOf("PENDING");
        log.info("Parsed status: {}", parsed);

        // Iterates over every available enum constant.
        for (PaymentStatus value : PaymentStatus.values()) {
            log.info("{} -> {}", value, value.getDescription());
        }

        // Uses enum values in a switch expression.
        log.info("Action: {}", getAction(status));
    }

    static String getAction(PaymentStatus status) {
        return switch (status) {
            case PENDING -> "Wait for payment confirmation";
            case APPROVED -> "Continue processing";
            case DECLINED -> "Notify payment failure";
            case REFUNDED -> "Confirm refund";
        };
    }

    enum PaymentStatus {

        PENDING("Payment is waiting for confirmation", false),
        APPROVED("Payment was successfully approved", true),
        DECLINED("Payment was declined", false),
        REFUNDED("Payment was refunded", false);

        private final String description;
        private final boolean successful;

        PaymentStatus(String description, boolean successful) {
            this.description = description;
            this.successful = successful;
        }

        String getDescription() {
            return description;
        }

        boolean isSuccessful() {
            return successful;
        }
    }
}