package com.ae.framework.listeners;

import com.ae.framework.driver.DriverManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

/**
 * Captures failure screenshots into Allure reports and logs test lifecycle events.
 */
public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info("START: {}.{}", result.getTestClass().getRealClass().getSimpleName(), result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("PASS: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("FAIL: {} -> {}", result.getMethod().getMethodName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error");

        WebDriver driver = DriverManager.getDriver();
        if (driver instanceof TakesScreenshot screenshotDriver) {
            byte[] png = screenshotDriver.getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failure Screenshot - " + result.getMethod().getMethodName(),
                    "image/png", new ByteArrayInputStream(png), ".png");
        }
    }
}
