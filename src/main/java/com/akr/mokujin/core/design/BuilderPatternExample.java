package com.akr.mokujin.core.design;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class BuilderPatternExample {

    public static void example() {
        log.info("--- RUNNING BUILDER PATTERN EXAMPLES ---");

        // Creates an object using a fluent builder instead of a large constructor.
        showBasicBuilder();

        // Demonstrates optional values and default configuration.
        showOptionalValues();

        // Demonstrates validation before the final object is created.
        showBuilderValidation();
    }

    static void showBasicBuilder() {
        final Product product = Product.builder()
                .id(1L)
                .name("Mechanical Keyboard")
                .price(new BigDecimal("499.90"))
                .category("Electronics")
                .available(true)
                .build();

        log.info("Product: {}", product);
    }

    static void showOptionalValues() {
        final Product product = Product.builder()
                .id(2L)
                .name("Monitor")
                .price(new BigDecimal("1499.90"))
                .build();

        log.info("Product with defaults: {}", product);
    }

    static void showBuilderValidation() {
        try {
            Product.builder()
                    .id(3L)
                    .price(new BigDecimal("199.90"))
                    .build();
        } catch (IllegalStateException exception) {
            log.warn("Invalid product: {}", exception.getMessage());
        }
    }

    static class Product {

        private final Long id;
        private final String name;
        private final BigDecimal price;
        private final String category;
        private final boolean available;

        private Product(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
            this.price = builder.price;
            this.category = builder.category;
            this.available = builder.available;
        }

        static Builder builder() {
            return new Builder();
        }

        @Override
        public String toString() {
            return "Product{id=%d, name='%s', price=%s, category='%s', available=%s}"
                    .formatted(id, name, price, category, available);
        }

        static class Builder {

            private Long id;
            private String name;
            private BigDecimal price;
            private String category = "General";
            private boolean available = true;

            Builder id(Long id) {
                this.id = id;
                return this;
            }

            Builder name(String name) {
                this.name = name;
                return this;
            }

            Builder price(BigDecimal price) {
                this.price = price;
                return this;
            }

            Builder category(String category) {
                this.category = category;
                return this;
            }

            Builder available(boolean available) {
                this.available = available;
                return this;
            }

            Product build() {
                if (name == null || name.isBlank()) {
                    throw new IllegalStateException("Name cannot be blank");
                }

                if (price == null || price.signum() < 0) {
                    throw new IllegalStateException("Price cannot be null or negative");
                }

                return new Product(this);
            }
        }
    }
}