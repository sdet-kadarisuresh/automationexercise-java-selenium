package com.ae.tests.base;

import com.ae.framework.config.ConfigReader;
import com.ae.framework.driver.DriverFactory;
import com.ae.framework.driver.DriverManager;
import com.ae.framework.pages.HomePage;
import com.ae.framework.pages.SignupFormPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

/**
 * Base test class handling per-thread WebDriver setup, clean teardown, and reusable user signup helpers.
 */
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void setUp(@Optional("") String browser) {
        WebDriver driver = DriverFactory.createDriver(browser);
        DriverManager.setDriver(driver);

        // Zero implicit wait so explicit WebDriverWait never compounds timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getPageLoadSeconds()));
        driver.manage().window().maximize();
        driver.get(ConfigReader.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = DriverManager.getDriver();
        if (driver != null) {
            driver.quit();
            DriverManager.unload();
        }
    }

    /**
     * Registers a fresh user on the fly so tests stay independent and safe for parallel runs.
     */
    protected HomePage registerFreshUser(String name, String email, String password) {
        SignupFormPage signupForm = new HomePage()
                .goToSignupLogin()
                .startSignup(name, email);

        return signupForm
                .fillRegistrationDetails(
                        password,
                        "Suresh",
                        "Kadari",
                        "QA Labs",
                        "123 Tech Park",
                        "India",
                        "Haryana",
                        "Gurugram",
                        "122001",
                        "0987654321"
                )
                .clickContinueToHome();
    }
}
