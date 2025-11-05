package ru.task5.application;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Settings {
    private final Properties properties = new Properties();

    public void load(String fileName) {
        try (InputStream in = Settings.class.getClassLoader().getResourceAsStream(fileName)) {
            if (in == null) {
                throw new IOException("Properties file not found: " + fileName);
            }
            properties.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load settings: " + e.getMessage(), e);
        }
    }

    public String getValue(String key) {
        return properties.getProperty(key);
    }

    public Long getLongValue(String key) {
        return Long.parseLong(properties.getProperty(key));
    }
}
