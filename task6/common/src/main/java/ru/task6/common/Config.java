package ru.task6.common;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.Properties;

public class Config {
    private final static Logger log = LogManager.getLogger(Config.class);
    private final String propertiesName = "app.properties";
    private final Properties properties = new Properties();

    public Config() {
        try (var inputStream = Config.class.getClassLoader().getResourceAsStream(propertiesName)) {
            if (inputStream == null) {
                log.error(() -> "Configuration file: " + propertiesName + " not found in classpath");
                throw new IllegalStateException("Missing " + propertiesName);
            }
            properties.load(inputStream);
        } catch (IOException e) {
            log.error(() -> "Error reading configuration", e);
        }
    }

    public int getPort(String key) {
        return Integer.parseInt(properties.getProperty(key));
    }

    public String getHost(String key) {
        return properties.getProperty(key);
    }
}
