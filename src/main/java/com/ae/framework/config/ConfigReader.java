package com.ae.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * Loads framework properties once at startup, allowing -D system property overrides from CI/Maven.
 */
public final class ConfigReader {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (stream == null) {
                throw new IllegalStateException("config.properties not found on classpath");
            }
            PROPS.load(stream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        // System properties (-Dbrowser=firefox) always take precedence over file defaults
        String sysProp = System.getProperty(key);
        return (sysProp != null && !sysProp.isBlank()) ? sysProp.trim() : PROPS.getProperty(key, "").trim();
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static int getExplicitWaitSeconds() {
        return Integer.parseInt(get("explicit.wait.seconds"));
    }

    public static int getPageLoadSeconds() {
        return Integer.parseInt(get("page.load.seconds"));
    }

    public static Path getDownloadDir() {
        return Paths.get(System.getProperty("user.dir"), get("download.dir")).toAbsolutePath();
    }
}
