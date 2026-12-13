package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class CartPage extends BasePage {

    public CartPage(Page page) {
        super(page);
    }

    @Step("Open cart page")
    public CartPage open() {
        navigate(page, "/checkout");
        return this;
    }

    public Locator rows() {
        return page.locator("table tbody tr");
    }

    public String nameAt(int row) {
        return rows().nth(row).locator("[data-test='product-title']").innerText().replace('\u00A0', ' ').trim();
    }

    public String priceAt(int row) {
        return rows().nth(row).locator("[data-test='product-price']").innerText().trim();
    }

    public String quantityAt(int row) {
        return rows().nth(row).locator("[data-test='product-quantity']").inputValue();
    }

    public String totalAt(int row) {
        return rows().nth(row).locator("[data-test='line-price']").innerText().trim();
    }

    @Step("Remove row {row} from cart")
    public CartPage removeRow(int row) {
        rows().nth(row).locator("a.btn-danger").click();
        return this;
    }

    @Step("Proceed to checkout")
    public CheckoutPage proceedToCheckout() {
        page.locator("[data-test='proceed-1']").click();
        return new CheckoutPage(page);
    }

    public Locator loginPromptSubmit() {
        return page.locator("[data-test='login-submit']");
    }

    public Locator guestCheckoutSubmit() {
        return page.locator("[data-test='guest-submit']");
    }
}
