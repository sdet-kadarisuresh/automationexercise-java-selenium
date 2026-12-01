package com.ae.framework.pages;

import org.openqa.selenium.By;

/**
 * Checkout Address Verification & Order Comment page (/checkout).
 */
public class CheckoutPage extends BasePage {

    private final By deliveryAddressLines = By.id("address_delivery");
    private final By billingAddressLines  = By.id("address_invoice");
    private final By orderCommentArea     = By.name("message");
    private final By placeOrderButton     = By.cssSelector("a[href='/payment']");

    public String getDeliveryAddressBlock() {
        return getText(deliveryAddressLines);
    }

    public String getBillingAddressBlock() {
        return getText(billingAddressLines);
    }

    public PaymentPage enterCommentAndPlaceOrder(String comment) {
        type(orderCommentArea, comment);
        click(placeOrderButton);
        return new PaymentPage();
    }
}
