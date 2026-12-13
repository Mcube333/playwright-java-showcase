package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class ProductsPage extends BasePage {

    public ProductsPage(Page page) {
        super(page);
    }

    @Step("Open products page")
    public ProductsPage open() {
        navigate(page, "/");
        productCards().first().waitFor();
        return this;
    }

    public Locator productCards() {
        return page.locator("a.card[data-test^='product-']");
    }

    public String nameOf(int index) {
        return productCards().nth(index).locator("[data-test='product-name']").innerText().trim();
    }

    public String priceOf(int index) {
        return productCards().nth(index).locator("[data-test='product-price']").innerText().trim();
    }

    @Step("Search products for '{term}'")
    public ProductsPage search(String term) {
        page.locator("[data-test='search-query']").fill(term);
        page.waitForResponse(
                r -> r.url().contains("/products/search") && r.status() == 200,
                () -> page.locator("[data-test='search-submit']").click());
        return this;
    }

    @Step("View product at index {index}")
    public ProductDetailsPage viewProduct(int index) {
        productCards().nth(index).click();
        ProductDetailsPage details = new ProductDetailsPage(page);
        details.name().waitFor();
        return details;
    }

    /** Clicks a product that is in stock (skips cards showing an 'Out of stock' badge). */
    @Step("View in-stock product #{inStockIndex}")
    public ProductDetailsPage viewInStockProduct(int inStockIndex) {
        Locator inStockCards = productCards().filter(new Locator.FilterOptions()
                .setHasNot(page.locator("[data-test='out-of-stock']")));
        inStockCards.nth(inStockIndex).click();
        ProductDetailsPage details = new ProductDetailsPage(page);
        details.name().waitFor();
        return details;
    }
}
