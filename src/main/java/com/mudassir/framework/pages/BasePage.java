package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

/** Shared header navigation for Practice Software Testing (Toolshop). */
public abstract class BasePage {

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    protected static void navigate(Page page, String path) {
        page.navigate(path);
    }

    public Locator loggedInAs() {
        return page.locator("[data-test='nav-menu']");
    }

    public Locator signInLink() {
        return page.locator("[data-test='nav-sign-in']");
    }

    public Locator cartBadge() {
        return page.locator("[data-test='nav-cart']");
    }

    @Step("Go to Products")
    public ProductsPage goToProducts() {
        page.locator("[data-test='nav-home']").click();
        ProductsPage products = new ProductsPage(page);
        products.productCards().first().waitFor();
        return products;
    }

    @Step("Go to Cart")
    public CartPage goToCart() {
        cartBadge().click();
        return new CartPage(page);
    }

    @Step("Go to Sign in")
    public LoginPage goToLogin() {
        signInLink().click();
        return new LoginPage(page);
    }

    @Step("Go to Contact")
    public ContactUsPage goToContactUs() {
        page.locator("[data-test='nav-contact']").click();
        return new ContactUsPage(page);
    }

    @Step("Log out")
    public LoginPage logout() {
        loggedInAs().click();
        page.locator("[data-test='nav-sign-out']").click();
        return new LoginPage(page);
    }
}
