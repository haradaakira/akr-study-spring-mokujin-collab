package com.akr.mokujin.core.stdlib;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class FileNioExample {

    private static final Path DIRECTORY = Path.of("nio-example");
    private static final Path FILE = DIRECTORY.resolve("example.txt");
    private static final Path COPY = DIRECTORY.resolve("example-copy.txt");

    public static void example() {
        log.info("--- RUNNING FILE NIO EXAMPLES ---");

        // Demonstrates Path creation and path information.
        showPath();

        // Creates a directory and a file.
        showFileCreation();

        // Writes text into a file.
        showWrite();

        // Reads text from a file.
        showRead();

        // Demonstrates common file checks.
        showFileChecks();

        // Copies a file.
        showCopy();

        // Lists files inside a directory.
        showDirectoryListing();

        // Deletes the created files and directory.
        showCleanup();
    }

    static void showPath() {
        final Path path = Path.of("documents", "example.txt");

        log.info("Path: {}", path);
        log.info("File name: {}", path.getFileName());
        log.info("Parent: {}", path.getParent());
        log.info("Absolute path: {}", path.toAbsolutePath());
    }

    static void showFileCreation() {
        try {
            Files.createDirectories(DIRECTORY);

            if (Files.notExists(FILE)) {
                Files.createFile(FILE);
            }

            log.info("File created: {}", FILE);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not create file", exception);
        }
    }

    static void showWrite() {
        final List<String> lines = List.of(
                "Java NIO",
                "Path and Files",
                "File system operations"
        );

        try {
            Files.write(FILE, lines);
            log.info("Content written to: {}", FILE);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not write file", exception);
        }
    }

    static void showRead() {
        try {
            final List<String> lines = Files.readAllLines(FILE);

            lines.forEach(line -> log.info("Line: {}", line));
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read file", exception);
        }
    }

    static void showFileChecks() {
        log.info("Exists: {}", Files.exists(FILE));
        log.info("Regular file: {}", Files.isRegularFile(FILE));
        log.info("Readable: {}", Files.isReadable(FILE));
        log.info("Writable: {}", Files.isWritable(FILE));
    }

    static void showCopy() {
        try {
            Files.copy(FILE, COPY, StandardCopyOption.REPLACE_EXISTING);
            log.info("File copied to: {}", COPY);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not copy file", exception);
        }
    }

    static void showDirectoryListing() {
        try (var paths = Files.list(DIRECTORY)) {
            paths.forEach(path -> log.info("Directory entry: {}", path.getFileName()));
        } catch (IOException exception) {
            throw new IllegalStateException("Could not list directory", exception);
        }
    }

    static void showCleanup() {
        try {
            Files.deleteIfExists(COPY);
            Files.deleteIfExists(FILE);
            Files.deleteIfExists(DIRECTORY);

            log.info("Example files removed");
        } catch (IOException exception) {
            throw new IllegalStateException("Could not clean up files", exception);
        }
    }
}