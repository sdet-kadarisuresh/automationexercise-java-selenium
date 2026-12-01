package com.ae.framework.pages;

import org.openqa.selenium.By;

/**
 * Account Deleted confirmation page (/delete_account).
 */
public class AccountDeletedPage extends BasePage {

    private final By accountDeletedHeading = By.cssSelector("h2[data-qa='account-deleted']");
    private final By continueButton        = By.cssSelector("a[data-qa='continue-button']");

    public boolean isAccountDeletedVisible() {
        return isVisible(accountDeletedHeading);
    }

    public String getConfirmationHeading() {
        return getText(accountDeletedHeading);
    }

    public HomePage clickContinue() {
        click(continueButton);
        return new HomePage();
    }
}
