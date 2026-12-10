package com.akr.mokujin.core.stdlib;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class ComparableComparatorExample {

    public static void example() {
        log.info("--- RUNNING COMPARABLE AND COMPARATOR EXAMPLES ---");

        final List<Product> products = createProducts();

        // Comparable defines the natural ordering of Product.
        showComparable(products);

        // Comparator defines an alternative ordering without changing Product.
        showComparator(products);

        // Comparator.comparing() creates a comparator from a property.
        showComparatorByPrice(products);

        // thenComparing() applies a secondary sorting rule.
        showMultipleCriteria(products);

        // reversed() reverses the comparator ordering.
        showReversedComparator(products);

        // nullsLast() defines how null values should be ordered.
        showNullHandling();
    }

    static void showComparable(List<Product> products) {
        final List<Product> sorted = new ArrayList<>(products);

        sorted.sort(null);

        log.info("Natural order by name: {}", sorted);
    }

    static void showComparator(List<Product> products) {
        final Comparator<Product> byPrice = (first, second) ->
                first.getPrice().compareTo(second.getPrice());

        final List<Product> sorted = products.stream()
                .sorted(byPrice)
                .toList();

        log.info("Ordered by price: {}", sorted);
    }

    static void showComparatorByPrice(List<Product> products) {
        final List<Product> sorted = products.stream()
                .sorted(Comparator.comparing(Product::getPrice))
                .toList();

        log.info("Comparator.comparing(): {}", sorted);
    }

    static void showMultipleCriteria(List<Product> products) {
        final Comparator<Product> comparator = Comparator
                .comparing(Product::getPrice)
                .thenComparing(Product::getName);

        final List<Product> sorted = products.stream()
                .sorted(comparator)
                .toList();

        log.info("Ordered by price and name: {}", sorted);
    }

    static void showReversedComparator(List<Product> products) {
        final List<Product> sorted = products.stream()
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .toList();

        log.info("Price descending: {}", sorted);
    }

    static void showNullHandling() {
        final List<String> names = new ArrayList<>(List.of("Keyboard", "Monitor", "Mouse"));
        names.add(null);

        names.sort(Comparator.nullsLast(Comparator.naturalOrder()));

        log.info("Nulls last: {}", names);
    }

    static List<Product> createProducts() {
        return List.of(
                new Product("Keyboard", new BigDecimal("499.90")),
                new Product("Mouse", new BigDecimal("199.90")),
                new Product("Monitor", new BigDecimal("1499.90")),
                new Product("Headset", new BigDecimal("499.90"))
        );
    }

    @Getter
    @ToString
    @AllArgsConstructor
    static class Product implements Comparable<Product> {

        private String name;
        private BigDecimal price;

        @Override
        public int compareTo(Product other) {
            return name.compareTo(other.name);
        }
    }
}