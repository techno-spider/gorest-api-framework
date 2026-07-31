package com.automation.config;

import com.automation.enums.ConfigKey;
import com.automation.enums.Environment;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {

    private static final Properties PROPERTIES = new Properties();


    static {
        loadProperties(Environment.resolve());
    }

    private ConfigManager() {}

    private static void loadProperties(Environment environment) {

        String propertiesFile = "config/" + environment.fileName();
        try (InputStream inputStream = ConfigManager.class.getClassLoader()
                                                          .getResourceAsStream(propertiesFile)) {
            if (inputStream == null) {
                throw new RuntimeException("Configuration file not found: " + propertiesFile);
            }
            PROPERTIES.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + propertiesFile, e);
        }
    }

    public static String getString(ConfigKey key) {
        String value = PROPERTIES.getProperty(key.key());
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Configuration key not found: " + key.key());
        }
        return value;
    }

    public static int getInt(ConfigKey key) {
        return Integer.parseInt(getString(key));
    }

    public static boolean getBoolean(ConfigKey key) {
        return Boolean.parseBoolean(getString(key));
    }
}
