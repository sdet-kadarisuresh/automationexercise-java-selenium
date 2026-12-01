package com.ae.framework.pages;

import org.openqa.selenium.By;

/**
 * Landing page and shared top/footer navigation bar for AutomationExercise.
 */
public class HomePage extends BasePage {

    private final By heroCarouselHeading = By.cssSelector("#slider-carousel .item.active h2");
    private final By navHome             = By.cssSelector("a[href='/']");
    private final By navProducts         = By.cssSelector("a[href='/products']");
    private final By navCart             = By.cssSelector("header a[href='/view_cart']");
    private final By navSignupLogin      = By.cssSelector("a[href='/login']");
    private final By navLogout           = By.cssSelector("a[href='/logout']");
    private final By navDeleteAccount    = By.cssSelector("a[href='/delete_account']");
    private final By navContactUs        = By.cssSelector("a[href='/contact_us']");
    private final By navTestCases        = By.cssSelector("header a[href='/test_cases']");
    private final By loggedInUserLabel   = By.xpath("//a[contains(text(),'Logged in as')]");

    // Footer newsletter subscription (note: site HTML uses 'susbscribe_email' typo)
    private final By subscribeHeading    = By.cssSelector(".single-widget h2");
    private final By subscribeEmailInput = By.id("susbscribe_email");
    private final By subscribeButton     = By.id("subscribe");
    private final By subscribeSuccessMsg = By.id("success-subscribe");
    private final By scrollUpArrow       = By.id("scrollUp");

    // Recommended items section at bottom of home page
    private final By recommendedTitle    = By.cssSelector(".recommended_items h2.title");
    private final By firstRecommendedAdd = By.cssSelector(".recommended_items .item.active .add-to-cart");
    private final By modalViewCart       = By.cssSelector("#cartModal a[href='/view_cart']");

    public boolean isHeroVisible() {
        return isVisible(heroCarouselHeading);
    }

    public String getHeroHeadingText() {
        return getText(heroCarouselHeading);
    }

    public ProductsPage goToProducts() {
        click(navProducts);
        return new ProductsPage();
    }

    public CartPage goToCart() {
        click(navCart);
        return new CartPage();
    }

    public LoginSignupPage goToSignupLogin() {
        click(navSignupLogin);
        return new LoginSignupPage();
    }

    public ContactUsPage goToContactUs() {
        click(navContactUs);
        return new ContactUsPage();
    }

    public void goToTestCases() {
        click(navTestCases);
    }

    public HomePage goToHome() {
        click(navHome);
        return this;
    }

    public LoginSignupPage logout() {
        click(navLogout);
        return new LoginSignupPage();
    }

    public AccountDeletedPage deleteAccount() {
        click(navDeleteAccount);
        return new AccountDeletedPage();
    }

    public boolean isUserLoggedIn() {
        return isVisible(loggedInUserLabel);
    }

    public String getLoggedInText() {
        return getText(loggedInUserLabel);
    }

    public HomePage scrollToFooter() {
        scrollToBottom();
        return this;
    }

    public String getSubscriptionHeading() {
        return getText(subscribeHeading);
    }

    public HomePage subscribeToNewsletter(String email) {
        scrollToFooter();
        type(subscribeEmailInput, email);
        click(subscribeButton);
        return this;
    }

    public String getSubscribeSuccessText() {
        return getText(subscribeSuccessMsg);
    }

    public String getSubscribeEmailValidationMessage() {
        return getHtml5ValidationMessage(subscribeEmailInput);
    }

    public HomePage clickScrollUpArrow() {
        click(scrollUpArrow);
        return this;
    }

    public HomePage scrollBackToTopManually() {
        scrollToTop();
        return this;
    }

    public long currentScrollPosition() {
        return getScrollY();
    }

    public boolean isRecommendedSectionVisible() {
        scrollToFooter();
        return isVisible(recommendedTitle);
    }

    public CartPage addFirstRecommendedItemToCart() {
        scrollToFooter();
        click(firstRecommendedAdd);
        click(modalViewCart);
        return new CartPage();
    }
}
