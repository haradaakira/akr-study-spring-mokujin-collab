package com.akr.mokujin.core.oop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Objects;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class EncapsulationExample {

    public static void example() {
        final BankAccount account = new BankAccount("ACC-1001", new BigDecimal("1000.00"));

        // State can only be changed through controlled methods.
        account.deposit(new BigDecimal("250.00"));
        account.withdraw(new BigDecimal("300.00"));

        // Internal fields are exposed only through read-only methods.
        log.info("Account number: {}", account.getNumber());
        log.info("Balance: {}", account.getBalance());
        log.info("Active: {}", account.isActive());

        // Changes the account state without exposing a public setter.
        account.deactivate();

        log.info("Active after deactivation: {}", account.isActive());
    }

    static final class BankAccount {

        private final String number;
        private BigDecimal balance;
        private boolean active;

        BankAccount(String number, BigDecimal initialBalance) {
            if (number == null || number.isBlank()) {
                throw new IllegalArgumentException("Account number cannot be blank");
            }

            Objects.requireNonNull(initialBalance, "Initial balance cannot be null");

            if (initialBalance.signum() < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative");
            }

            this.number = number;
            this.balance = initialBalance;
            this.active = true;
        }

        String getNumber() {
            return number;
        }

        BigDecimal getBalance() {
            return balance;
        }

        boolean isActive() {
            return active;
        }

        void deposit(BigDecimal amount) {
            ensureActive();
            validatePositiveAmount(amount);

            balance = balance.add(amount);
        }

        void withdraw(BigDecimal amount) {
            ensureActive();
            validatePositiveAmount(amount);

            if (amount.compareTo(balance) > 0) {
                throw new IllegalArgumentException("Insufficient balance");
            }

            balance = balance.subtract(amount);
        }

        void deactivate() {
            active = false;
        }

        private void ensureActive() {
            if (!active) {
                throw new IllegalStateException("The account is inactive");
            }
        }

        private static void validatePositiveAmount(BigDecimal amount) {
            Objects.requireNonNull(amount, "Amount cannot be null");

            if (amount.signum() <= 0) {
                throw new IllegalArgumentException("Amount must be greater than zero");
            }
        }
    }
}