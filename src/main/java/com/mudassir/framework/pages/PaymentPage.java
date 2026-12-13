package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class PaymentPage extends BasePage {

    public PaymentPage(Page page) {
        super(page);
    }

    @Step("Pay with Cash on Delivery and confirm order")
    public PaymentPage payWithCashOnDelivery() {
        page.locator("[data-test='payment-method']").selectOption("cash-on-delivery");
        page.locator("[data-test='finish']").click();
        paymentSuccessMessage().waitFor();
        page.locator("[data-test='finish']").click();
        return this;
    }

    public Locator paymentSuccessMessage() {
        return page.locator("[data-test='payment-success-message']");
    }

    public Locator orderConfirmation() {
        return page.locator("#order-confirmation");
    }
}
