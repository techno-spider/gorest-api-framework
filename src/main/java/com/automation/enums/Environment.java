package com.automation.enums;

import lombok.experimental.Helper;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum Environment {

    QA, DEV, PROD;
    private static final Environment DEFAULT = QA;

    // 1. Cache the values to avoid array cloning on every resolve() call
    private static final Environment[] VALUES = Environment.values();

    public static Environment resolve() {
        String env = System.getProperty("env");

        if (env == null || env.isBlank()) {
            env = System.getenv("ENV");
        }

        if (env == null || env.isBlank()) {
            return DEFAULT;
        }
        // Effectively final variable for the lambda
        final String targetEnv = env.trim();

        return Arrays.stream(VALUES)
                     .filter(environment -> environment.name()
                                                       .equalsIgnoreCase(targetEnv))
                     .findFirst()
                     .orElseThrow(() -> new IllegalArgumentException(String.format(
                             "Invalid environment: '%s'. Supported environments are: %s",
                             targetEnv,
                             getSupportedEnvironments())));
    }

    public String fileName() {
        return name().toLowerCase() + ".properties";
    }

    // Helper to dynamically generate the supported list for error messages
    private static String getSupportedEnvironments() {
        return Arrays.stream(VALUES)
                     .map(Enum::name)
                     .collect(Collectors.joining(", "));
    }
}
