package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(Page page) {
        super(page);
    }

    public Locator name() {
        return page.locator("[data-test='product-name']");
    }

    public Locator price() {
        return page.locator("[data-test='unit-price']");
    }

    public Locator description() {
        return page.locator("[data-test='product-description']");
    }

    public Locator badges() {
        return page.locator("span.badge");
    }

    @Step("Add product to cart")
    public ProductDetailsPage addToCart() {
        page.waitForResponse(
                r -> r.url().contains("/carts") && ("POST".equals(r.request().method()) || "PUT".equals(r.request().method())),
                () -> page.locator("[data-test='add-to-cart']").click());
        cartBadge().waitFor();
        return this;
    }

    @Step("Set quantity to {quantity} and add to cart")
    public CartPage addToCartWithQuantity(int quantity) {
        page.locator("[data-test='quantity']").fill(String.valueOf(quantity));
        addToCart();
        return goToCart();
    }
}
