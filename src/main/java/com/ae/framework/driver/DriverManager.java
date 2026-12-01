package com.ae.framework.driver;

import org.openqa.selenium.WebDriver;

/**
 * Holds each test thread's isolated WebDriver instance so parallel TestNG runs never collide.
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void setDriver(WebDriver driver) {
        DRIVER.set(driver);
    }

    // Always call remove() in @AfterMethod to prevent memory leaks when threads are pooled
    public static void unload() {
        DRIVER.remove();
    }
}
