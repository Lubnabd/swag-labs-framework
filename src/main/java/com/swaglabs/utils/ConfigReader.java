// why didnt i mention webdriver driver = new chromedriver() here?

package com.swaglabs.utils;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new IllegalStateException(
                        "config.properties not found");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to load configuration", e);
        }
    }

    public static String getProperty(String key) {
        String value = System.getProperty(
                key, properties.getProperty(key));

        if (value == null) {
            throw new IllegalArgumentException(
                    "Missing property: " + key);
        }

        return value;
    }
}