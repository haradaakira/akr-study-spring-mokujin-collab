package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class StringExample {

    public static void example() {
        log.info("--- RUNNING STRING EXAMPLES ---");

        // Demonstrates different ways to create strings.
        showStringCreation();

        // Demonstrates the difference between == and equals().
        showStringComparison();

        // Demonstrates that String objects are immutable.
        showStringImmutability();

        // Demonstrates common String operations.
        showCommonOperations();

        // Demonstrates searching inside a string.
        showStringSearch();

        // Demonstrates replacing and removing content.
        showStringReplacement();

        // Demonstrates splitting and joining strings.
        showSplitAndJoin();

        // Demonstrates formatted strings.
        showStringFormatting();

        // Demonstrates multiline strings using text blocks.
        showTextBlock();

        // Demonstrates blank and empty string checks.
        showEmptyAndBlank();
    }

    static void showStringCreation() {
        final String literal = "Java";
        final String object = new String("Java");

        log.info("String literal: {}", literal);
        log.info("String object: {}", object);
    }

    static void showStringComparison() {
        final String first = "Java";
        final String second = "Java";
        final String third = new String("Java");

        log.info("first == second: {}", first == second);
        log.info("first == third: {}", first == third);
        log.info("first.equals(third): {}", first.equals(third));
        log.info(
                "equalsIgnoreCase: {}",
                first.equalsIgnoreCase("JAVA")
        );
    }

    static void showStringImmutability() {
        final String original = "Java";
        final String modified = original.concat(" Core");

        log.info("Original: {}", original);
        log.info("Modified: {}", modified);
    }

    static void showCommonOperations() {
        final String text = "  Java Core Fundamentals  ";

        log.info("Length: {}", text.length());
        log.info("Trimmed: '{}'", text.trim());
        log.info("Stripped: '{}'", text.strip());
        log.info("Uppercase: {}", text.toUpperCase());
        log.info("Lowercase: {}", text.toLowerCase());
        log.info("Character at index 2: {}", text.charAt(2));
        log.info("Substring: {}", text.strip().substring(5));
    }

    static void showStringSearch() {
        final String text = "Java Core Fundamentals";

        log.info("Contains 'Core': {}", text.contains("Core"));
        log.info("Starts with 'Java': {}", text.startsWith("Java"));
        log.info("Ends with 'Fundamentals': {}",
                text.endsWith("Fundamentals"));
        log.info("Index of 'Core': {}", text.indexOf("Core"));
        log.info("Last index of 'a': {}", text.lastIndexOf('a'));
    }

    static void showStringReplacement() {
        final String text = "Java is difficult";

        log.info(
                "Replaced text: {}",
                text.replace("difficult", "powerful")
        );

        log.info(
                "Digits removed: {}",
                "Order-12345".replaceAll("\\d", "")
        );
    }

    static void showSplitAndJoin() {
        final String technologies = "Java,Spring,PostgreSQL";
        final String[] values = technologies.split(",");

        for (String value : values) {
            log.info("Technology: {}", value);
        }

        final String joined = String.join(
                " | ",
                "Java",
                "Spring",
                "Docker"
        );

        log.info("Joined values: {}", joined);
    }

    static void showStringFormatting() {
        final String language = "Java";
        final int version = 21;

        final String formatted = String.format(
                "%s version %d",
                language,
                version
        );

        log.info("Formatted string: {}", formatted);
    }

    static void showTextBlock() {
        final String json = """
                {
                  "language": "Java",
                  "version": 21
                }
                """;

        log.info("Text block:\n{}", json);
    }

    static void showEmptyAndBlank() {
        final String empty = "";
        final String blank = "   ";

        log.info("Empty string is empty: {}", empty.isEmpty());
        log.info("Blank string is empty: {}", blank.isEmpty());
        log.info("Blank string is blank: {}", blank.isBlank());
    }
}