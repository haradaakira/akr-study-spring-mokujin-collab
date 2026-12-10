package com.akr.mokujin.core.stdlib;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class RegexExample {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private static final Pattern PLATE_PATTERN = Pattern.compile(
            "\\b[A-Z]{3}[0-9][A-Z0-9][0-9]{2}\\b"
    );

    public static void example() {
        log.info("--- RUNNING REGEX EXAMPLES ---");

        // matches: validates the entire text.
        validateEmail("john@example.com");

        // find + group: extracts matches from a larger text.
        extractLicensePlates(
                "Cars: ABC1D23, XYZ9K87 and invalid plate AB1234."
        );

        // replaceAll: removes every non-digit character.
        normalizePhoneNumber("(41) 99999-1234");

        // split: divides text using one or more spaces.
        splitWords("Java   Spring Boot   Regex");
    }

    static void validateEmail(String email) {
        final boolean valid = EMAIL_PATTERN
                .matcher(email)
                .matches();

        log.info("Email '{}' is valid: {}", email, valid);
    }

    static void extractLicensePlates(String text) {
        final Matcher matcher = PLATE_PATTERN.matcher(text);

        while (matcher.find()) {
            log.info("Plate found: {}", matcher.group());
        }
    }

    static void normalizePhoneNumber(String phoneNumber) {
        final String normalized =
                phoneNumber.replaceAll("\\D", "");

        log.info("Normalized phone number: {}", normalized);
    }

    static void splitWords(String text) {
        final String[] words = text.split("\\s+");

        for (String word : words) {
            log.info("Word: {}", word);
        }
    }
}