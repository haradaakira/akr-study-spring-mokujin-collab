package com.akr.mokujin.core.oop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class ImmutabilityExample {

    public static void example() {
        log.info("--- RUNNING IMMUTABILITY EXAMPLES ---");

        // Demonstrates an immutable object whose state cannot change after creation.
        showImmutableObject();

        // Demonstrates that final prevents reference reassignment, not object mutation.
        showFinalReference();

        // Demonstrates defensive copying of mutable collections.
        showDefensiveCopy();

        // Demonstrates immutable collection factories.
        showImmutableCollections();

        // Demonstrates creating a new object instead of modifying the existing one.
        showCopyWithModification();
    }

    static void showImmutableObject() {
        final UserProfile profile = new UserProfile("Alex", 30);

        log.info("Profile: {}", profile);
        log.info("Name: {}", profile.name());
        log.info("Age: {}", profile.age());
    }

    static void showFinalReference() {
        final List<String> technologies = new ArrayList<>();

        technologies.add("Java");
        technologies.add("Spring");

        log.info("Final reference with mutable object: {}", technologies);

        // This would not compile:
        // technologies = new ArrayList<>();
    }

    static void showDefensiveCopy() {
        final List<String> permissions = new ArrayList<>();
        permissions.add("READ");
        permissions.add("WRITE");

        final Account account = new Account("ACC-1001", permissions);

        // Changing the original list does not affect the object.
        permissions.add("DELETE");

        log.info("Original list: {}", permissions);
        log.info("Account permissions: {}", account.getPermissions());

        // The returned list cannot be modified.
        try {
            account.getPermissions().add("ADMIN");
        } catch (UnsupportedOperationException exception) {
            log.warn("Account permissions cannot be modified");
        }
    }

    static void showImmutableCollections() {
        final List<String> languages = List.of("Java", "Kotlin", "Scala");

        log.info("Immutable list: {}", languages);

        try {
            languages.add("Groovy");
        } catch (UnsupportedOperationException exception) {
            log.warn("List.of() cannot be modified");
        }
    }

    static void showCopyWithModification() {
        final UserProfile original = new UserProfile("Alex", 30);
        final UserProfile updated = new UserProfile(original.name(), 31);

        log.info("Original: {}", original);
        log.info("Updated: {}", updated);
    }

    record UserProfile(String name, int age) {
    }

    static final class Account {

        private final String number;
        private final List<String> permissions;

        Account(String number, List<String> permissions) {
            this.number = number;
            this.permissions = List.copyOf(permissions);
        }

        String getNumber() {
            return number;
        }

        List<String> getPermissions() {
            return permissions;
        }
    }
}