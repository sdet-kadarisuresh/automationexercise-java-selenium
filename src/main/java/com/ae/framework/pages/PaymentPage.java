package com.ae.framework.pages;

import org.openqa.selenium.By;

/**
 * Payment Card Entry, Order Confirmation & Invoice Download page (/payment & /payment_done).
 */
public class PaymentPage extends BasePage {

    private final By nameOnCardInput    = By.cssSelector("input[data-qa='name-on-card']");
    private final By cardNumberInput    = By.cssSelector("input[data-qa='card-number']");
    private final By cvcInput           = By.cssSelector("input[data-qa='cvc']");
    private final By expiryMonthInput   = By.cssSelector("input[data-qa='expiry-month']");
    private final By expiryYearInput    = By.cssSelector("input[data-qa='expiry-year']");
    private final By payButton          = By.cssSelector("button[data-qa='pay-button']");

    private final By orderPlacedHeading = By.cssSelector("h2[data-qa='order-placed']");
    private final By downloadInvoiceBtn = By.cssSelector("a.check_out");
    private final By continueButton     = By.cssSelector("a[data-qa='continue-button']");

    public PaymentPage submitPayment(String nameOnCard, String cardNum, String cvc, String month, String year) {
        type(nameOnCardInput, nameOnCard);
        type(cardNumberInput, cardNum);
        type(cvcInput, cvc);
        type(expiryMonthInput, month);
        type(expiryYearInput, year);
        click(payButton);
        return this;
    }

    public PaymentPage clickPayWithoutDetails() {
        click(payButton);
        return this;
    }

    public String getNameOnCardValidationMessage() {
        return getHtml5ValidationMessage(nameOnCardInput);
    }

    public boolean isOrderPlacedVisible() {
        return isVisible(orderPlacedHeading);
    }

    public PaymentPage clickDownloadInvoice() {
        click(downloadInvoiceBtn);
        return this;
    }

    public HomePage clickContinue() {
        click(continueButton);
        return new HomePage();
    }
}
