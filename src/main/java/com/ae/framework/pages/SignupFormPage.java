package com.ae.framework.pages;

import org.openqa.selenium.By;

/**
 * Full Account Registration Form (/signup) and Account Created confirmation.
 */
public class SignupFormPage extends BasePage {

    private final By formTitle           = By.xpath("//b[text()='Enter Account Information']");
    private final By titleMrRadio        = By.id("id_gender1");
    private final By passwordInput       = By.id("password");
    private final By daysDropdown        = By.id("days");
    private final By monthsDropdown      = By.id("months");
    private final By yearsDropdown       = By.id("years");
    private final By newsletterCheckbox  = By.id("newsletter");
    private final By specialOffersBox    = By.id("optin");

    private final By firstNameInput      = By.id("first_name");
    private final By lastNameInput       = By.id("last_name");
    private final By companyInput        = By.id("company");
    private final By address1Input       = By.id("address1");
    private final By countryDropdown     = By.id("country");
    private final By stateInput          = By.id("state");
    private final By cityInput           = By.id("city");
    private final By zipcodeInput        = By.id("zipcode");
    private final By mobileInput         = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    private final By accountCreatedTitle = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton      = By.cssSelector("a[data-qa='continue-button']");

    public boolean isAccountFormVisible() {
        return isVisible(formTitle);
    }

    public SignupFormPage fillRegistrationDetails(
            String password,
            String firstName,
            String lastName,
            String company,
            String address,
            String country,
            String state,
            String city,
            String zip,
            String mobile) {

        click(titleMrRadio);
        type(passwordInput, password);
        selectByText(daysDropdown, "15");
        selectByText(monthsDropdown, "May");
        selectByText(yearsDropdown, "1998");
        click(newsletterCheckbox);
        click(specialOffersBox);

        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(companyInput, company);
        type(address1Input, address);
        selectByText(countryDropdown, country);
        type(stateInput, state);
        type(cityInput, city);
        type(zipcodeInput, zip);
        type(mobileInput, mobile);
        click(createAccountButton);
        return this;
    }

    public boolean isAccountCreatedVisible() {
        return isVisible(accountCreatedTitle);
    }

    public HomePage clickContinueToHome() {
        click(continueButton);
        return new HomePage();
    }
}
