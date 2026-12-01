package com.ae.tests;

import com.ae.framework.pages.HomePage;
import com.ae.framework.pages.ProductDetailPage;
import com.ae.framework.pages.ProductsPage;
import com.ae.framework.utils.PriceUtils;
import com.ae.tests.base.BaseTest;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Positive, negative, and boundary tests for Product Catalog, Search, Category/Brand Filters, and Reviews.
 */
public class ProductCatalogAndSearchTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC-08: Verify All Products page loads full catalog")
    public void shouldDisplayAllProductsCatalog() {
        ProductsPage productsPage = new HomePage().goToProducts();

        assertThat(productsPage.getPageHeading()).isEqualToIgnoringCase("ALL PRODUCTS");
        assertThat(productsPage.getProductCount()).isGreaterThanOrEqualTo(30);
    }

    @Test(groups = {"smoke", "regression"}, description = "TC-09: Verify Product Detail metadata fields")
    public void shouldDisplayCompleteProductDetails() {
        ProductDetailPage detailPage = new HomePage()
                .goToProducts()
                .openProductByIndex(1);

        assertThat(detailPage.getProductName()).isNotBlank();
        assertThat(detailPage.getCategory()).contains("Category:");
        assertThat(PriceUtils.parseAmount(detailPage.getPriceText())).isPositive();
        assertThat(detailPage.getAvailability()).contains("Availability:");
        assertThat(detailPage.getCondition()).contains("Condition:");
        assertThat(detailPage.getBrand()).contains("Brand:");
    }

    @Test(groups = {"smoke", "regression"}, description = "TC-10: Search valid product keyword returns matching items")
    public void shouldReturnMatchingProductsForValidSearch() {
        ProductsPage productsPage = new HomePage()
                .goToProducts()
                .searchProduct("Jeans");

        assertThat(productsPage.getPageHeading()).isEqualToIgnoringCase("SEARCHED PRODUCTS");
        List<String> titles = productsPage.getVisibleProductNames();
        assertThat(titles).isNotEmpty();
        assertThat(titles).allSatisfy(title -> assertThat(title.toLowerCase()).contains("jeans"));
    }

    @Test(groups = {"regression"}, description = "TC-11: Negative search with unknown keyword returns empty result cleanly")
    public void shouldReturnZeroProductsForNonExistentKeyword() {
        ProductsPage productsPage = new HomePage()
                .goToProducts()
                .searchProduct("xyznonexistentproduct999");

        assertThat(productsPage.getPageHeading()).isEqualToIgnoringCase("SEARCHED PRODUCTS");
        assertThat(productsPage.getProductCount()).isZero();
    }

    @Test(groups = {"regression"}, description = "TC-12: Boundary search with empty input keeps catalog intact")
    public void shouldKeepCatalogIntactOnEmptySearch() {
        ProductsPage productsPage = new HomePage()
                .goToProducts()
                .searchProduct("");

        assertThat(productsPage.getProductCount()).isGreaterThan(0);
    }

    @Test(groups = {"regression"}, description = "TC-13: Filter catalog by Category Women -> Dress")
    public void shouldFilterProductsByCategory() {
        ProductsPage productsPage = new HomePage()
                .goToProducts()
                .filterByCategory("Women", "Dress");

        assertThat(productsPage.getPageHeading()).isEqualToIgnoringCase("WOMEN - DRESS PRODUCTS");
        assertThat(productsPage.getProductCount()).isGreaterThan(0);
    }

    @Test(groups = {"regression"}, description = "TC-14: Filter catalog by Brand Polo")
    public void shouldFilterProductsByBrand() {
        ProductsPage productsPage = new HomePage()
                .goToProducts()
                .filterByBrand("Polo");

        assertThat(productsPage.getPageHeading()).isEqualToIgnoringCase("BRAND - POLO PRODUCTS");
        assertThat(productsPage.getProductCount()).isGreaterThan(0);
    }

    @Test(groups = {"regression"}, description = "TC-15: Submit valid product review and verify blank review validation")
    public void shouldSubmitProductReviewAndValidateBlankSubmission() {
        ProductDetailPage detailPage = new HomePage()
                .goToProducts()
                .openProductByIndex(1);

        // Negative check: submitting empty review triggers HTML5 required validation
        detailPage.submitReview("", "", "");
        assertThat(detailPage.getReviewNameValidationMessage()).isNotBlank();

        // Positive check: valid review submission shows thank-you confirmation
        detailPage.submitReview("Suresh", "suresh.qa@example.com", "Good fabric quality and accurate sizing.");
        assertThat(detailPage.isReviewSuccessVisible()).isTrue();
        assertThat(detailPage.getReviewSuccessMessage()).isEqualTo("Thank you for your review.");
    }
}
