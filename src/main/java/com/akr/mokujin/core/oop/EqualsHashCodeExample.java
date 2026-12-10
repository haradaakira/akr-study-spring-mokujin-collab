package com.akr.mokujin.core.oop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class EqualsHashCodeExample {

    public static void example() {
        log.info("--- RUNNING EQUALS AND HASHCODE EXAMPLES ---");

        // Demonstrates logical equality between different object instances.
        showEquals();

        // Demonstrates that equal objects must produce the same hash code.
        showHashCode();

        // Demonstrates how HashSet uses equals() and hashCode().
        showHashSetBehavior();

        // Demonstrates what happens when equality-related data changes.
        showMutableKeyProblem();
    }

    static void showEquals() {
        final Product first = new Product(1L, "Keyboard");
        final Product second = new Product(1L, "Keyboard");
        final Product third = new Product(2L, "Mouse");

        log.info("Same reference: {}", first == second);
        log.info("Same logical value: {}", first.equals(second));
        log.info("Different product: {}", first.equals(third));
    }

    static void showHashCode() {
        final Product first = new Product(1L, "Keyboard");
        final Product second = new Product(1L, "Keyboard");

        log.info("First hashCode: {}", first.hashCode());
        log.info("Second hashCode: {}", second.hashCode());
        log.info("Same hashCode: {}", first.hashCode() == second.hashCode());
    }

    static void showHashSetBehavior() {
        final Set<Product> products = new HashSet<>();

        products.add(new Product(1L, "Keyboard"));
        products.add(new Product(1L, "Keyboard"));
        products.add(new Product(2L, "Mouse"));

        log.info("HashSet size: {}", products.size());
        log.info("Products: {}", products);
    }

    static void showMutableKeyProblem() {
        final MutableProduct product = new MutableProduct(1L, "Keyboard");
        final Set<MutableProduct> products = new HashSet<>();

        products.add(product);

        log.info("Contains before change: {}", products.contains(product));

        product.setId(99L);

        log.info("Contains after change: {}", products.contains(product));
    }

    static final class Product {

        private final Long id;
        private final String name;

        Product(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }

            if (!(object instanceof Product product)) {
                return false;
            }

            return Objects.equals(id, product.id)
                    && Objects.equals(name, product.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }

        @Override
        public String toString() {
            return "Product{id=%d, name='%s'}".formatted(id, name);
        }
    }

    static final class MutableProduct {

        private Long id;
        private final String name;

        MutableProduct(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        void setId(Long id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }

            if (!(object instanceof MutableProduct product)) {
                return false;
            }

            return Objects.equals(id, product.id)
                    && Objects.equals(name, product.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }
    }
}