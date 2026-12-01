package com.ae.framework.pages;

import com.ae.framework.utils.PriceUtils;
import com.ae.framework.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Shopping Cart table, line-item math verification, item removal, and checkout entry (/view_cart).
 */
public class CartPage extends BasePage {

    private final By cartRows              = By.cssSelector("#cart_info_table tbody tr");
    private final By proceedToCheckoutBtn  = By.cssSelector("a.check_out");
    private final By checkoutModalLogin    = By.cssSelector("#checkoutModal a[href='/login']");
    private final By emptyCartBanner       = By.id("empty_cart");
    private final By emptyCartHereLink     = By.cssSelector("#empty_cart a[href='/products']");

    public int getCartItemCount() {
        return findAll(cartRows).size();
    }

    public String getItemName(int oneBasedRow) {
        By loc = By.cssSelector(String.format("#cart_info_table tbody tr:nth-child(%d) td.cart_description h4 a", oneBasedRow));
        return getText(loc);
    }

    public int getItemUnitPrice(int oneBasedRow) {
        By loc = By.cssSelector(String.format("#cart_info_table tbody tr:nth-child(%d) td.cart_price p", oneBasedRow));
        return PriceUtils.parseAmount(getText(loc));
    }

    public int getItemQuantity(int oneBasedRow) {
        By loc = By.cssSelector(String.format("#cart_info_table tbody tr:nth-child(%d) td.cart_quantity button", oneBasedRow));
        return Integer.parseInt(getText(loc));
    }

    public int getItemLineTotal(int oneBasedRow) {
        By loc = By.cssSelector(String.format("#cart_info_table tbody tr:nth-child(%d) td.cart_total p", oneBasedRow));
        return PriceUtils.parseAmount(getText(loc));
    }

    public List<String> getAllCartItemNames() {
        return findAll(By.cssSelector("#cart_info_table tbody td.cart_description h4 a"))
                .stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }

    public CartPage removeItemAtRow(int oneBasedRow) {
        By rowLocator = By.cssSelector(String.format("#cart_info_table tbody tr:nth-child(%d)", oneBasedRow));
        By deleteBtn  = By.cssSelector(String.format("#cart_info_table tbody tr:nth-child(%d) a.cart_quantity_delete", oneBasedRow));
        click(deleteBtn);
        // Wait until the row is removed from DOM before checking remaining count
        WaitHelper.waitForInvisibility(rowLocator);
        return this;
    }

    public boolean isCartEmptyBannerVisible() {
        return isVisible(emptyCartBanner);
    }

    public ProductsPage clickHereToBuyProducts() {
        click(emptyCartHereLink);
        return new ProductsPage();
    }

    public CheckoutPage proceedToCheckoutLoggedIn() {
        click(proceedToCheckoutBtn);
        return new CheckoutPage();
    }

    public CartPage clickCheckoutAsGuest() {
        click(proceedToCheckoutBtn);
        return this;
    }

    public boolean isRegisterLoginPromptVisible() {
        return isVisible(checkoutModalLogin);
    }

    public LoginSignupPage clickRegisterLoginFromCheckoutModal() {
        click(checkoutModalLogin);
        return new LoginSignupPage();
    }
}
