package com.akr.mokujin.core.java;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings("all")
public class AnnotationExample {

    public static void example() {
        log.info("--- RUNNING ANNOTATION EXAMPLES ---");

        // Demonstrates reading an annotation applied to a class.
        showClassAnnotation();

        // Demonstrates reading an annotation applied to a method.
        showMethodAnnotation();

        // Demonstrates annotation attributes and default values.
        showAnnotationAttributes();
    }

    static void showClassAnnotation() {
        final ServiceInfo annotation = PaymentService.class.getAnnotation(ServiceInfo.class);

        log.info("Service name: {}", annotation.name());
        log.info("Version: {}", annotation.version());
    }

    static void showMethodAnnotation() {
        for (Method method : PaymentService.class.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Audited.class)) {
                log.info("Audited method: {}", method.getName());
            }
        }
    }

    static void showAnnotationAttributes() {
        final Audited annotation;

        try {
            annotation = PaymentService.class
                    .getDeclaredMethod("processPayment")
                    .getAnnotation(Audited.class);
        } catch (NoSuchMethodException exception) {
            throw new IllegalStateException("Method not found", exception);
        }

        log.info("Action: {}", annotation.action());
        log.info("Enabled: {}", annotation.enabled());
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface ServiceInfo {

        String name();

        int version() default 1;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface Audited {

        String action();

        boolean enabled() default true;
    }

    @ServiceInfo(name = "Payment Service", version = 2)
    static class PaymentService {

        @Audited(action = "PROCESS_PAYMENT")
        void processPayment() {
            log.info("Processing payment");
        }

        void checkStatus() {
            log.info("Checking payment status");
        }
    }
}