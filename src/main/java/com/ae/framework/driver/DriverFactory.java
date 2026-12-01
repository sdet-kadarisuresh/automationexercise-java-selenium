package com.ae.framework.driver;

import com.ae.framework.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * Creates configured browser instances (Selenium 4 Manager auto-handles driver binaries).
 */
public final class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);

    private DriverFactory() {
    }

    public static WebDriver createDriver(String browserName) {
        String browser = (browserName == null || browserName.isBlank())
                ? ConfigReader.getBrowser()
                : browserName.trim().toLowerCase();
        boolean headless = ConfigReader.isHeadless();

        Path downloadDir = ensureDownloadDir();
        log.info("Launching {} (headless={})", browser, headless);

        return switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                if (headless) {
                    options.addArguments("--headless=new");
                }
                options.addArguments("--window-size=1920,1080", "--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");
                // Disable Chrome save-address / save-password popups that block checkout flows
                Map<String, Object> prefs = new HashMap<>();
                prefs.put("download.default_directory", downloadDir.toString());
                prefs.put("download.prompt_for_download", false);
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);
                prefs.put("autofill.profile_enabled", false);
                options.setExperimentalOption("prefs", prefs);
                yield new ChromeDriver(options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("-headless");
                }
                options.addPreference("browser.download.folderList", 2);
                options.addPreference("browser.download.dir", downloadDir.toString());
                options.addPreference("browser.helperApps.neverAsk.saveToDisk", "text/plain,application/pdf,application/octet-stream");
                yield new FirefoxDriver(options);
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                if (headless) {
                    options.addArguments("--headless=new");
                }
                options.addArguments("--window-size=1920,1080");
                yield new EdgeDriver(options);
            }
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    private static Path ensureDownloadDir() {
        Path dir = ConfigReader.getDownloadDir();
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            throw new RuntimeException("Could not create download directory: " + dir, e);
        }
        return dir;
    }
}
