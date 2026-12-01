package com.ae.tests;

import com.ae.framework.config.ConfigReader;
import com.ae.framework.pages.*;
import com.ae.framework.utils.RandomData;
import com.ae.tests.base.BaseTest;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * End-to-End Checkout, Address Integrity, Guest Guard, Payment Validation, and Invoice Download tests.
 */
public class CheckoutAndOrderTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC-23: Place order by registering during checkout")
    public void shouldPlaceOrderByRegisteringDuringCheckout() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("chk_reg");

        CartPage cart = new HomePage()
                .goToProducts()
                .addProductToCartAndViewCart(1)
                .clickCheckoutAsGuest();

        assertThat(cart.isRegisterLoginPromptVisible()).isTrue();

        HomePage loggedInHome = cart.clickRegisterLoginFromCheckoutModal()
                .startSignup(name, email)
                .fillRegistrationDetails(
                        "Order@123", "Suresh", "Kadari", "QA Corp",
                        "Plot 45 Cyber Hub", "India", "Haryana", "Gurugram", "122002", "0987654321"
                )
                .clickContinueToHome();

        CheckoutPage checkout = loggedInHome
                .goToCart()
                .proceedToCheckoutLoggedIn();

        assertThat(checkout.getDeliveryAddressBlock()).contains("Plot 45 Cyber Hub", "Gurugram");
        assertThat(checkout.getBillingAddressBlock()).contains("Plot 45 Cyber Hub", "Gurugram");

        PaymentPage payment = checkout
                .enterCommentAndPlaceOrder("Deliver between 10 AM and 6 PM.")
                .submitPayment("Kadari Suresh", "4111111111111111", "311", "12", "2028");

        assertThat(payment.isOrderPlacedVisible()).isTrue();

        payment.clickContinue().deleteAccount();
    }

    @Test(groups = {"regression"}, description = "TC-24: Place order by registering before adding items")
    public void shouldPlaceOrderWhenRegisteredBeforeCheckout() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("pre_reg");

        HomePage home = registerFreshUser(name, email, "Order@123");

        CheckoutPage checkout = home
                .goToProducts()
                .addProductToCartAndViewCart(2)
                .proceedToCheckoutLoggedIn();

        assertThat(checkout.getDeliveryAddressBlock()).contains("123 Tech Park", "Gurugram");

        PaymentPage payment = checkout
                .enterCommentAndPlaceOrder("Leave package at reception.")
                .submitPayment("Kadari Suresh", "4242424242424242", "123", "08", "2029");

        assertThat(payment.isOrderPlacedVisible()).isTrue();
        payment.clickContinue().deleteAccount();
    }

    @Test(groups = {"regression"}, description = "TC-25: Guest checkout triggers Register/Login modal guard")
    public void shouldPromptGuestToRegisterOrLoginOnCheckout() {
        CartPage cart = new HomePage()
                .goToProducts()
                .addProductToCartAndViewCart(1)
                .clickCheckoutAsGuest();

        assertThat(cart.isRegisterLoginPromptVisible()).isTrue();
        assertThat(cart.getCurrentUrl()).contains("/view_cart");
    }

    @Test(groups = {"regression"}, description = "TC-26: Negative payment blocks submission when card fields are blank")
    public void shouldBlockOrderSubmissionWhenCardDetailsAreEmpty() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("neg_pay");

        HomePage home = registerFreshUser(name, email, "Order@123");

        PaymentPage payment = home
                .goToProducts()
                .addProductToCartAndViewCart(1)
                .proceedToCheckoutLoggedIn()
                .enterCommentAndPlaceOrder("Testing blank payment validation.")
                .clickPayWithoutDetails();

        assertThat(payment.getNameOnCardValidationMessage()).isNotBlank();
        assertThat(payment.isOrderPlacedVisible()).isFalse();

        new HomePage().deleteAccount();
    }

    @Test(groups = {"regression"}, description = "TC-27: Download invoice file after placing order and verify non-empty file")
    public void shouldDownloadInvoiceAfterOrderPlacement() throws Exception {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("inv_dl");

        Path invoicePath = ConfigReader.getDownloadDir().resolve("invoice.txt");
        Files.deleteIfExists(invoicePath);

        HomePage home = registerFreshUser(name, email, "Order@123");

        PaymentPage payment = home
                .goToProducts()
                .addProductToCartAndViewCart(1)
                .proceedToCheckoutLoggedIn()
                .enterCommentAndPlaceOrder("Invoice verification test.")
                .submitPayment("Kadari Suresh", "4111111111111111", "311", "11", "2028");

        assertThat(payment.isOrderPlacedVisible()).isTrue();
        payment.clickDownloadInvoice();

        // Poll download folder cleanly without Thread.sleep
        new WebDriverWait(com.ae.framework.driver.DriverManager.getDriver(), Duration.ofSeconds(10))
                .until(d -> Files.exists(invoicePath));

        assertThat(Files.size(invoicePath)).isGreaterThan(0L);

        payment.clickContinue().deleteAccount();
    }
}
