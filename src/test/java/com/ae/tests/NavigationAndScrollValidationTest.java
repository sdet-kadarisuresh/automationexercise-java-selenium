package com.ae.tests;

import com.ae.framework.driver.DriverManager;
import com.ae.framework.pages.HomePage;
import com.ae.tests.base.BaseTest;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI Navigation, Scroll Up/Down controls, and 404 negative route handling tests.
 */
public class NavigationAndScrollValidationTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC-34: Verify Home page hero banner and branding text")
    public void shouldLoadHomePageHeroBanner() {
        HomePage home = new HomePage();

        assertThat(home.isHeroVisible()).isTrue();
        assertThat(home.getHeroHeadingText()).containsIgnoringCase("Full-Fledged practice website");
    }

    @Test(groups = {"regression"}, description = "TC-35: Scroll down to footer and return via floating Scroll-Up arrow")
    public void shouldScrollBackToTopUsingArrowButton() {
        HomePage home = new HomePage().scrollToFooter();
        assertThat(home.getSubscriptionHeading()).isEqualToIgnoringCase("SUBSCRIPTION");
        assertThat(home.currentScrollPosition()).isGreaterThan(500L);

        home.clickScrollUpArrow();
        assertThat(home.isHeroVisible()).isTrue();
    }

    @Test(groups = {"regression"}, description = "TC-36: Scroll down and scroll back up manually without arrow")
    public void shouldScrollBackToTopManually() {
        HomePage home = new HomePage().scrollToFooter();
        assertThat(home.currentScrollPosition()).isGreaterThan(500L);

        home.scrollBackToTopManually();
        assertThat(home.currentScrollPosition()).isEqualTo(0L);
        assertThat(home.isHeroVisible()).isTrue();
    }

    @Test(groups = {"regression"}, description = "TC-37: Negative route returns clean 404 page without blank crash")
    public void shouldRender404PageForUnknownRoute() {
        DriverManager.getDriver().get("https://automationexercise.com/nonexistent-route-qa-check");
        String bodyText = DriverManager.getDriver().getPageSource();

        assertThat(bodyText).containsIgnoringCase("404");
    }
}
