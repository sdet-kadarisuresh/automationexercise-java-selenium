package com.ae.tests;

import com.ae.framework.pages.ContactUsPage;
import com.ae.framework.pages.HomePage;
import com.ae.framework.utils.RandomData;
import com.ae.tests.base.BaseTest;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Positive and negative tests for Contact Us (file upload + JS alert) and Newsletter Subscriptions.
 */
public class ContactAndSubscriptionTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC-28: Submit Contact Us form with file attachment and accept alert")
    public void shouldSubmitContactUsFormWithFileUpload() {
        Path attachment = Paths.get(System.getProperty("user.dir"),
                "src", "test", "resources", "test-data", "sample-contact.txt");

        ContactUsPage contactPage = new HomePage().goToContactUs();
        assertThat(contactPage.isHeadingVisible()).isTrue();

        contactPage
                .fillFormAndAttachFile(
                        "Kadari Suresh",
                        RandomData.uniqueEmail("contact"),
                        "Order Tracking Inquiry",
                        "Verifying automated file attachment and alert confirmation.",
                        attachment
                )
                .submitAndAcceptAlert();

        assertThat(contactPage.getSuccessMessage())
                .isEqualTo("Success! Your details have been submitted successfully.");

        HomePage returnedHome = contactPage.clickHome();
        assertThat(returnedHome.isHeroVisible()).isTrue();
    }

    @Test(groups = {"regression"}, description = "TC-29: Negative Contact Us blocks submission when email is blank")
    public void shouldBlockContactUsWhenEmailIsBlank() {
        ContactUsPage contactPage = new HomePage()
                .goToContactUs()
                .clickSubmitExpectingValidationError();

        assertThat(contactPage.getEmailValidationMessage()).isNotBlank();
    }

    @Test(groups = {"smoke", "regression"}, description = "TC-30: Subscribe to newsletter from Home page footer")
    public void shouldSubscribeNewsletterFromHomePage() {
        HomePage home = new HomePage()
                .scrollToFooter()
                .subscribeToNewsletter(RandomData.uniqueEmail("sub_home"));

        assertThat(home.getSubscribeSuccessText())
                .isEqualTo("You have been successfully subscribed!");
    }

    @Test(groups = {"regression"}, description = "TC-31: Subscribe to newsletter from Cart page footer")
    public void shouldSubscribeNewsletterFromCartPage() {
        HomePage home = new HomePage();
        home.goToCart();

        home.subscribeToNewsletter(RandomData.uniqueEmail("sub_cart"));
        assertThat(home.getSubscribeSuccessText())
                .isEqualTo("You have been successfully subscribed!");
    }

    @Test(groups = {"regression"}, description = "TC-32: Negative newsletter subscription rejects malformed email")
    public void shouldRejectInvalidEmailInNewsletterSubscription() {
        HomePage home = new HomePage()
                .subscribeToNewsletter("invalid-email-format");

        assertThat(home.getSubscribeEmailValidationMessage()).isNotBlank();
    }

    @Test(groups = {"regression"}, description = "TC-33: Navigate to Test Cases page and verify URL")
    public void shouldNavigateToTestCasesPage() {
        HomePage home = new HomePage();
        home.goToTestCases();

        assertThat(home.getCurrentUrl()).contains("/test_cases");
        assertThat(home.getPageTitle()).containsIgnoringCase("Test Cases");
    }
}
