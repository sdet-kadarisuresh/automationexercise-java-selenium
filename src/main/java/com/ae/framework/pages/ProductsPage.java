package com.ae.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Product catalog, search, category/brand sidebar filters, and quick add-to-cart.
 */
public class ProductsPage extends BasePage {

    private final By pageHeading         = By.cssSelector(".features_items h2.title");
    private final By productCards        = By.cssSelector(".features_items .product-image-wrapper");
    private final By productTitles       = By.cssSelector(".features_items .productinfo p");
    private final By searchInput         = By.id("search_product");
    private final By searchButton        = By.id("submit_search");

    private final By continueShoppingBtn = By.cssSelector("#cartModal button.close-modal");
    private final By modalViewCartLink   = By.cssSelector("#cartModal a[href='/view_cart']");

    public String getPageHeading() {
        return getText(pageHeading);
    }

    public int getProductCount() {
        return findAll(productCards).size();
    }

    public List<String> getVisibleProductNames() {
        return findAll(productTitles).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }

    public ProductsPage searchProduct(String keyword) {
        type(searchInput, keyword);
        click(searchButton);
        return this;
    }

    public ProductDetailPage openProductByIndex(int oneBasedIndex) {
        By viewProductLink = By.xpath(
                String.format("(//a[contains(text(),'View Product')])[%d]", oneBasedIndex));
        click(viewProductLink);
        return new ProductDetailPage();
    }

    public ProductsPage addProductToCartAndContinue(int productId) {
        // Use data-product-id directly so hover overlay animation isn't required
        By addBtn = By.cssSelector(String.format(".productinfo a[data-product-id='%d']", productId));
        click(addBtn);
        click(continueShoppingBtn);
        return this;
    }

    public CartPage addProductToCartAndViewCart(int productId) {
        By addBtn = By.cssSelector(String.format(".productinfo a[data-product-id='%d']", productId));
        click(addBtn);
        click(modalViewCartLink);
        return new CartPage();
    }

    public ProductsPage filterByCategory(String parentCategory, String subCategory) {
        By parent = By.xpath(String.format("//a[@href='#%s']", parentCategory));
        click(parent);
        By sub = By.xpath(String.format("//div[@id='%s']//a[contains(text(),'%s')]", parentCategory, subCategory));
        click(sub);
        return this;
    }

    public ProductsPage filterByBrand(String brandName) {
        By brandLink = By.xpath(String.format("//div[@class='brands-name']//a[contains(.,'%s')]", brandName));
        click(brandLink);
        return this;
    }
}
