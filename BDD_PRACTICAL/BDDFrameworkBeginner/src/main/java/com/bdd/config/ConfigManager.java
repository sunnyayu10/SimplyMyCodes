package com.bdd.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

	private static final Properties props = new Properties();

    static {
        try (InputStream is = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("config/config.properties")) {
            if (is == null) throw new RuntimeException("config.properties not found in resources/config");
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private ConfigManager() {}

    public static String get(ConfigProperties c) {
        String override = System.getProperty(c.key());
        return override != null ? override : props.getProperty(c.key());
    }

    public static int getInt(ConfigProperties c) {
        return Integer.parseInt(get(c));
    }

    public static boolean getBoolean(ConfigProperties c) {
        return Boolean.parseBoolean(get(c));
    }
}
