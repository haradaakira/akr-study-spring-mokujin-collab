package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public final class SubstringExample {

    public static void example() {
        log.info("--- RUNNING SUBSTRING EXAMPLES ---");

        final String text = "Java Core Fundamentals";

        // Extracts text from the given index until the end.
        showSubstringFromIndex(text);

        // Extracts text between the start index and the exclusive end index.
        showSubstringBetweenIndexes(text);

        // Extracts text dynamically using the position of a delimiter.
        showSubstringUsingIndexOf(text);

        // Extracts the file extension.
        showFileExtension();

        // Extracts the domain from an email.
        showEmailDomain();
    }

    static void showSubstringFromIndex(String text) {
        log.info("Substring from index 5: {}", text.substring(5));
    }

    static void showSubstringBetweenIndexes(String text) {
        log.info("Substring from index 0 to 4: {}", text.substring(0, 4));
    }

    static void showSubstringUsingIndexOf(String text) {
        final int firstSpace = text.indexOf(' ');

        log.info(
                "Substring using indexOf: {}",
                text.substring(0, firstSpace)
        );
    }

    static void showFileExtension() {
        final String fileName = "report.pdf";

        final String extension = fileName.substring(
                fileName.lastIndexOf('.') + 1
        );

        log.info("File extension: {}", extension);
    }

    static void showEmailDomain() {
        final String email = "john.doe@example.com";

        final String domain = email.substring(
                email.indexOf('@') + 1
        );

        log.info("Email domain: {}", domain);
    }
}