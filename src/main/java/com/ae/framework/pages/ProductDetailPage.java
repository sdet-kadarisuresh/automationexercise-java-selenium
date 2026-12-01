package com.ae.framework.pages;

import org.openqa.selenium.By;

/**
 * Single Product Details, Quantity Input, and Customer Review Form (/product_details/{id}).
 */
public class ProductDetailPage extends BasePage {

    private final By productName         = By.cssSelector(".product-information h2");
    private final By categoryLabel       = By.xpath("//div[@class='product-information']/p[contains(text(),'Category:')]");
    private final By priceLabel          = By.cssSelector(".product-information span span");
    private final By availabilityLabel   = By.xpath("//div[@class='product-information']/p[b[text()='Availability:']]");
    private final By conditionLabel      = By.xpath("//div[@class='product-information']/p[b[text()='Condition:']]");
    private final By brandLabel          = By.xpath("//div[@class='product-information']/p[b[text()='Brand:']]");

    private final By quantityInput       = By.id("quantity");
    private final By addToCartButton     = By.cssSelector("button.cart");
    private final By modalViewCartLink   = By.cssSelector("#cartModal a[href='/view_cart']");

    // Review section
    private final By reviewNameInput     = By.id("name");
    private final By reviewEmailInput    = By.id("email");
    private final By reviewTextArea      = By.id("review");
    private final By submitReviewButton  = By.id("button-review");
    private final By reviewSuccessAlert  = By.cssSelector("#review-section .alert-success span");

    public String getProductName() {
        return getText(productName);
    }

    public String getCategory() {
        return getText(categoryLabel);
    }

    public String getPriceText() {
        return getText(priceLabel);
    }

    public String getAvailability() {
        return getText(availabilityLabel);
    }

    public String getCondition() {
        return getText(conditionLabel);
    }

    public String getBrand() {
        return getText(brandLabel);
    }

    public ProductDetailPage setQuantity(String qty) {
        type(quantityInput, qty);
        return this;
    }

    public String getQuantityValidationMessage() {
        return getHtml5ValidationMessage(quantityInput);
    }

    public CartPage addToCartAndViewCart() {
        click(addToCartButton);
        click(modalViewCartLink);
        return new CartPage();
    }

    public ProductDetailPage clickAddToCart() {
        click(addToCartButton);
        return this;
    }

    public ProductDetailPage submitReview(String name, String email, String reviewText) {
        type(reviewNameInput, name);
        type(reviewEmailInput, email);
        type(reviewTextArea, reviewText);
        click(submitReviewButton);
        return this;
    }

    public boolean isReviewSuccessVisible() {
        return isVisible(reviewSuccessAlert);
    }

    public String getReviewSuccessMessage() {
        return getText(reviewSuccessAlert);
    }

    public String getReviewNameValidationMessage() {
        return getHtml5ValidationMessage(reviewNameInput);
    }
}
