package com.ae.framework.pages;

import com.ae.framework.driver.DriverManager;
import com.ae.framework.utils.WaitHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/**
 * Shared browser helpers for all Page Objects.
 * Kept intentionally simple and readable without over-engineered wrappers.
 */
public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(getClass());

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }

    protected void click(By locator) {
        WebElement element = WaitHelper.waitForClickable(locator);
        String targetHref = element.getAttribute("href");
        scrollToCenter(element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            // Sticky bottom ad banners on practice sites occasionally overlap footer/lower buttons
            log.warn("Click intercepted on {}, retrying via JS click", locator);
            ((JavascriptExecutor) driver()).executeScript("arguments[0].click();", element);
        }
        if (targetHref != null && !targetHref.isBlank()) {
            handleGoogleVignetteAd(targetHref);
        }
    }

    /**
     * Practice sites using AdSense occasionally intercept link clicks with #google_vignette overlays.
     * If detected, navigate directly to the intended href so tests stay deterministic.
     */
    private void handleGoogleVignetteAd(String targetHref) {
        try {
            String currentUrl = driver().getCurrentUrl();
            if (currentUrl.contains("#google_vignette")) {
                log.info("Google Vignette ad detected at {}, recovering cleanly", currentUrl);
                if (targetHref != null && targetHref.startsWith("http")) {
                    driver().get(targetHref);
                } else {
                    driver().get(currentUrl.split("#google_vignette")[0]);
                }
            }
        } catch (Exception ignored) {
            // Ignore if an alert is currently open (e.g. Contact Us JS alert)
        }
    }

    protected void type(By locator, String text) {
        WebElement element = WaitHelper.waitForVisible(locator);
        scrollToCenter(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return WaitHelper.waitForVisible(locator).getText().trim();
    }

    protected boolean isVisible(By locator) {
        try {
            return WaitHelper.waitForVisible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    protected List<WebElement> findAll(By locator) {
        return driver().findElements(locator);
    }

    protected void selectByText(By locator, String visibleText) {
        WebElement dropdown = WaitHelper.waitForVisible(locator);
        scrollToCenter(dropdown);
        new Select(dropdown).selectByVisibleText(visibleText);
    }

    protected void scrollToCenter(WebElement element) {
        ((JavascriptExecutor) driver()).executeScript(
                "arguments[0].scrollIntoView({behavior: 'instant', block: 'center'});", element);
    }

    protected void scrollToBottom() {
        ((JavascriptExecutor) driver()).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    protected void scrollToTop() {
        ((JavascriptExecutor) driver()).executeScript("window.scrollTo(0, 0);");
    }

    protected long getScrollY() {
        Object y = ((JavascriptExecutor) driver()).executeScript("return window.pageYOffset;");
        return y instanceof Number n ? n.longValue() : 0L;
    }

    /**
     * Reads browser's native HTML5 validationMessage (used for negative blank/invalid email assertions).
     */
    public String getHtml5ValidationMessage(By locator) {
        WebElement element = WaitHelper.waitForVisible(locator);
        return element.getAttribute("validationMessage");
    }

    public String getCurrentUrl() {
        return driver().getCurrentUrl();
    }

    public String getPageTitle() {
        return driver().getTitle();
    }
}
