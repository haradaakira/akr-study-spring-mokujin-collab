package com.akr.mokujin.core.stdlib;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import java.io.*;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class SerializationExample {

    private static final String FILE_NAME = "user.ser";

    public static void example() {
        log.info("--- RUNNING SERIALIZATION EXAMPLES ---");

        // Serializes an object into a file.
        showSerialization();

        // Deserializes the object back into memory.
        showDeserialization();

        // Demonstrates that transient fields are not serialized.
        showTransientField();
    }

    static void showSerialization() {
        final User user = new User(1L, "John Doe", "secret-token");

        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(user);
            log.info("Serialized user: {}", user);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not serialize object", exception);
        }
    }

    static void showDeserialization() {
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            final User user = (User) input.readObject();
            log.info("Deserialized user: {}", user);
        } catch (IOException | ClassNotFoundException exception) {
            throw new IllegalStateException("Could not deserialize object", exception);
        }
    }

    static void showTransientField() {
        final User original = new User(2L, "Jane Doe", "temporary-token");

        try (
                ByteArrayOutputStream bytes = new ByteArrayOutputStream();
                ObjectOutputStream output = new ObjectOutputStream(bytes)
        ) {
            output.writeObject(original);

            try (ObjectInputStream input =
                         new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {

                final User restored = (User) input.readObject();

                log.info("Original: {}", original);
                log.info("Restored: {}", restored);
                log.info("Transient token after deserialization: {}", restored.token);
            }
        } catch (IOException | ClassNotFoundException exception) {
            throw new IllegalStateException("Could not serialize object", exception);
        }
    }

    @ToString
    @AllArgsConstructor
    static class User implements Serializable {

        private static final long serialVersionUID = 1L;

        private Long id;
        private String name;
        private transient String token;
    }
}