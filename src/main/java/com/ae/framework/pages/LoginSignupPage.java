package com.ae.framework.pages;

import org.openqa.selenium.By;

/**
 * Combined Login and New User Signup page (/login).
 */
public class LoginSignupPage extends BasePage {

    private final By loginHeader       = By.cssSelector(".login-form h2");
    private final By loginEmailInput   = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordInput= By.cssSelector("input[data-qa='login-password']");
    private final By loginButton       = By.cssSelector("button[data-qa='login-button']");
    private final By loginErrorText    = By.cssSelector(".login-form p");

    private final By signupHeader      = By.cssSelector(".signup-form h2");
    private final By signupNameInput   = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailInput  = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton      = By.cssSelector("button[data-qa='signup-button']");
    private final By signupErrorText   = By.cssSelector(".signup-form p");

    public boolean isLoginSectionVisible() {
        return isVisible(loginHeader);
    }

    public boolean isSignupSectionVisible() {
        return isVisible(signupHeader);
    }

    public HomePage loginWithValidCredentials(String email, String password) {
        type(loginEmailInput, email);
        type(loginPasswordInput, password);
        click(loginButton);
        return new HomePage();
    }

    public LoginSignupPage submitInvalidLogin(String email, String password) {
        type(loginEmailInput, email);
        type(loginPasswordInput, password);
        click(loginButton);
        return this;
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorText);
    }

    public String getLoginEmailValidationMessage() {
        return getHtml5ValidationMessage(loginEmailInput);
    }

    public SignupFormPage startSignup(String name, String email) {
        type(signupNameInput, name);
        type(signupEmailInput, email);
        click(signupButton);
        return new SignupFormPage();
    }

    public LoginSignupPage submitDuplicateSignup(String name, String email) {
        type(signupNameInput, name);
        type(signupEmailInput, email);
        click(signupButton);
        return this;
    }

    public String getSignupErrorMessage() {
        return getText(signupErrorText);
    }

    public String getSignupEmailValidationMessage() {
        return getHtml5ValidationMessage(signupEmailInput);
    }
}
