package com.altkred.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();
    private static boolean isLoaded = false;

    private ConfigReader() {} // prevent instantiation

    public static void loadConfig() {
        if (!isLoaded) {
            try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
                properties.load(fis);
                isLoaded = true;
                System.out.println("✅ Config loaded successfully");
            } catch (IOException e) {
                throw new RuntimeException("❌ Failed to load config.properties", e);
            }
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("❌ Property not found in config.properties: " + key);
        }
        return value;
    }
}
