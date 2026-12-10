package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class RecordExample {

    public static void example() {
        final Product product = new Product(
                1L,
                "Mechanical Keyboard",
                new BigDecimal("499.90")
        );

        // Record components automatically generate accessor methods.
        log.info("Id: {}", product.id());
        log.info("Name: {}", product.name());
        log.info("Price: {}", product.price());

        // Records automatically implement equals(), hashCode(), and toString().
        final Product sameProduct = new Product(
                1L,
                "Mechanical Keyboard",
                new BigDecimal("499.90")
        );

        log.info("Product: {}", product);
        log.info("Products are equal: {}", product.equals(sameProduct));

        // Records can contain custom behavior.
        log.info("Expensive product: {}", product.isExpensive());
    }

    record Product(Long id, String name, BigDecimal price) {

        Product {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("Id must be greater than zero");
            }

            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Name cannot be blank");
            }

            if (price == null || price.signum() < 0) {
                throw new IllegalArgumentException("Price cannot be negative");
            }
        }

        boolean isExpensive() {
            return price.compareTo(new BigDecimal("300.00")) > 0;
        }
    }
}