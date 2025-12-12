package com.example.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * ConfigManager
 *
 * User guide:
 * - Purpose: Load and cache Java `Properties` files from the classpath for easy access to configuration values.
 * - Default file: `env/dev.properties`.
 *
 * Public API:
 * - get(String fileName, String key) : load value from a specific properties file (returns `null` if key missing).
 * - get(String key) : load value from the default properties file.
 * - get(String fileName, String key, String defaultValue) : return `defaultValue` if key missing.
 * - getOrDefault(String key, String defaultValue) : return `defaultValue` from default file.
 * - getApiBaseUrl() : convenience accessor for `api.base.url` from default file.
 *
 * Behavior & error handling:
 * - Properties are loaded from the classpath once on first access and cached in-memory.
 * - If a requested properties file is not found on the classpath a `RuntimeException` is thrown.
 * - If an I/O error occurs while loading, a `RuntimeException` is thrown with the underlying cause.
 * - Missing keys return `null` unless a default value variant is used.
 *
 * Cache & concurrency:
 * - The cache is `propertiesCache` backed by a `HashMap`.
 * - `HashMap` is not thread-safe; replace with `ConcurrentHashMap` or add synchronization for concurrent use.
 * - There is no runtime invalidation or reload mechanism; to refresh values, restart the JVM or extend this class.
 *
 * Examples:
 * - String dbUrl = ConfigManager.get("env/prod.properties", "db.url");
 * - String apiUrl = ConfigManager.get("api.base.url");
 * - String timeout = ConfigManager.get("env/prod.properties", "request.timeout", "30");
 *
 * Maintenance notes:
 * - Ensure properties files are placed under `src/main/resources` so they are on the classpath.
 * - Consider adding unit-test hooks or a reload method if tests need to replace config at runtime.
 */
public class ConfigManager {

    private static final String DEFAULT_FILE = "env/dev.properties";   // Default properties file
    private static final Map<String, Properties> propertiesCache = new HashMap<>();

    private ConfigManager() {
        // Prevent instantiation
    }

    /**
     * Loads the given properties file from classpath if not already loaded
     */
    private static Properties loadProperties(String fileName) {
        if (propertiesCache.containsKey(fileName)) {
            return propertiesCache.get(fileName);
        }

        Properties properties = new Properties();
        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new RuntimeException("Properties file not found: " + fileName);
            }
            properties.load(input);
            propertiesCache.put(fileName, properties);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties file: " + fileName, e);
        }

        return properties;
    }

    /**
     * Get a property value by key from a specific properties file
     */
    public static String get(String fileName, String key) {
        Properties properties = loadProperties(fileName);
        return properties.getProperty(key);
    }

    /**
     * Get a property value by key from default "dev.properties"
     */
    public static String get(String key) {
        Properties properties = loadProperties(DEFAULT_FILE);
        return properties.getProperty(key);
    }

    /**
     * Optional: get property with default value from a specific properties file
     */
    public static String get(String fileName, String key, String defaultValue) {
        Properties properties = loadProperties(fileName);
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Optional: get property with default value from default file
     */
    public static String getOrDefault(String key, String defaultValue) {
        Properties properties = loadProperties(DEFAULT_FILE);
        return properties.getProperty(key, defaultValue);
    }

    public static String getApiBaseUrl() {
        return get("api.base.url");
    }

}
