package com.ae.tests;

import com.ae.framework.pages.CartPage;
import com.ae.framework.pages.HomePage;
import com.ae.framework.pages.LoginSignupPage;
import com.ae.framework.pages.ProductDetailPage;
import com.ae.framework.pages.ProductsPage;
import com.ae.framework.utils.RandomData;
import com.ae.tests.base.BaseTest;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Positive, negative, and pricing math validation tests for the Shopping Cart.
 */
public class CartAndPricingValidationTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC-16: Add two distinct products and validate line-item math")
    public void shouldAddMultipleProductsAndValidateLineTotals() {
        CartPage cart = new HomePage()
                .goToProducts()
                .addProductToCartAndContinue(1)
                .addProductToCartAndViewCart(2);

        assertThat(cart.getCartItemCount()).isEqualTo(2);

        for (int row = 1; row <= 2; row++) {
            int unitPrice = cart.getItemUnitPrice(row);
            int qty       = cart.getItemQuantity(row);
            int lineTotal = cart.getItemLineTotal(row);

            assertThat(qty).isEqualTo(1);
            assertThat(lineTotal).isEqualTo(unitPrice * qty);
        }
    }

    @Test(groups = {"regression"}, description = "TC-17: Custom quantity (4) from detail page updates cart total accurately")
    public void shouldCalculateTotalCorrectlyForCustomQuantity() {
        ProductDetailPage detailPage = new HomePage()
                .goToProducts()
                .openProductByIndex(1);

        CartPage cart = detailPage
                .setQuantity("4")
                .addToCartAndViewCart();

        assertThat(cart.getCartItemCount()).isEqualTo(1);
        assertThat(cart.getItemQuantity(1)).isEqualTo(4);
        assertThat(cart.getItemLineTotal(1)).isEqualTo(cart.getItemUnitPrice(1) * 4);
    }

    @Test(groups = {"regression"}, description = "TC-18: Remove product from cart displays empty cart message")
    public void shouldRemoveProductAndShowEmptyCartBanner() {
        CartPage cart = new HomePage()
                .goToProducts()
                .addProductToCartAndViewCart(1);

        assertThat(cart.getCartItemCount()).isEqualTo(1);

        cart.removeItemAtRow(1);
        assertThat(cart.getCartItemCount()).isZero();
        assertThat(cart.isCartEmptyBannerVisible()).isTrue();
    }

    @Test(groups = {"regression"}, description = "TC-19: Empty cart 'here' link navigates back to products catalog")
    public void shouldNavigateToProductsFromEmptyCartLink() {
        CartPage emptyCart = new HomePage().goToCart();
        assertThat(emptyCart.isCartEmptyBannerVisible()).isTrue();

        ProductsPage productsPage = emptyCart.clickHereToBuyProducts();
        assertThat(productsPage.getCurrentUrl()).contains("/products");
        assertThat(productsPage.getProductCount()).isGreaterThan(0);
    }

    @Test(groups = {"regression"}, description = "TC-20: Add item from Recommended Items section at bottom of home page")
    public void shouldAddRecommendedItemToCart() {
        HomePage home = new HomePage();
        assertThat(home.isRecommendedSectionVisible()).isTrue();

        CartPage cart = home.addFirstRecommendedItemToCart();
        assertThat(cart.getCartItemCount()).isEqualTo(1);
    }

    @Test(groups = {"regression"}, description = "TC-21: Cart items persist after user searches, adds to cart, and logs in")
    public void shouldRetainCartItemsAfterUserLogin() {
        String name = RandomData.uniqueName();
        String email = RandomData.uniqueEmail("cartpersist");

        // Provision user and log out so cart starts as guest session
        HomePage home = registerFreshUser(name, email, "Pass@1234");
        home.logout();

        // Search and add product as guest
        CartPage guestCart = new HomePage()
                .goToProducts()
                .searchProduct("Men Tshirt")
                .addProductToCartAndViewCart(2);
        assertThat(guestCart.getAllCartItemNames()).isNotEmpty();

        // Log in and verify cart still holds the added item
        LoginSignupPage loginPage = new HomePage().goToSignupLogin();
        CartPage userCart = loginPage
                .loginWithValidCredentials(email, "Pass@1234")
                .goToCart();
        assertThat(userCart.getCartItemCount()).isGreaterThanOrEqualTo(1);

        new HomePage().deleteAccount();
    }

    @Test(groups = {"regression"}, description = "TC-22: Negative boundary quantity '0' triggers HTML5 min validation")
    public void shouldRejectZeroQuantityOnProductDetailPage() {
        ProductDetailPage detailPage = new HomePage()
                .goToProducts()
                .openProductByIndex(1)
                .setQuantity("0")
                .clickAddToCart();

        // Browser min="1" attribute prevents zero-quantity add when present
        String msg = detailPage.getQuantityValidationMessage();
        assertThat(msg).isNotNull();
    }
}
