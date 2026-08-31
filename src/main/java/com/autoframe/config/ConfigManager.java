package com.autoframe.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Singleton config reader. Loads env-specific properties first,
 * falls back to the default config.properties if env file doesn't exist.
 * System properties always override file values (useful for CI overrides).
 */
public final class ConfigManager {

    private static final Logger log = LogManager.getLogger(ConfigManager.class);
    private static volatile ConfigManager instance;
    private final Properties props = new Properties();

    private ConfigManager() {
        String env = System.getProperty("env", "qa");
        String envFile = "src/main/resources/config-" + env + ".properties";
        try (FileInputStream fis = new FileInputStream(envFile)) {
            props.load(fis);
            log.info("Config loaded for env: {}", env);
        } catch (IOException ex) {
            log.warn("No env-specific config found for '{}', falling back to default", env);
            try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
                props.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Cannot load config.properties — framework cannot start", e);
            }
        }
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    public String get(String key) {
        String value = System.getProperty(key, props.getProperty(key));
        if (value == null) {
            throw new RuntimeException("Missing required config key: '" + key + "'");
        }
        return value.trim();
    }

    public String get(String key, String defaultValue) {
        return System.getProperty(key, props.getProperty(key, defaultValue)).trim();
    }

    public int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key, "false"));
    }
}
