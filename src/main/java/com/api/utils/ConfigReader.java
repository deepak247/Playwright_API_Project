package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads key/value pairs from config.properties (on the classpath).
 * Centralizing config here means no class ever hardcodes a URL or key directly -
 * change the environment in one place only.
 */
public class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties not found on classpath");
            }
            PROPERTIES.load(input);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Missing property in config.properties: " + key);
        }
        return value;
    }
}
