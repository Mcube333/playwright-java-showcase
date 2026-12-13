package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.mudassir.framework.data.TestUser;
import io.qameta.allure.Step;

public class CheckoutPage extends BasePage {

    public CheckoutPage(Page page) {
        super(page);
    }

    @Step("Continue past sign-in step")
    public CheckoutPage proceedAsLoggedInUser() {
        page.locator("[data-test='proceed-2']").click();
        return this;
    }

    public Locator streetInput() {
        return page.locator("[data-test='street']");
    }

    public Locator cityInput() {
        return page.locator("[data-test='city']");
    }

    @Step("Confirm billing address and proceed to payment")
    public PaymentPage confirmAddress(TestUser user) {
        Locator houseNumber = page.locator("[data-test='house_number']");
        if (houseNumber.isVisible() && houseNumber.inputValue().isBlank()) {
            houseNumber.fill(user.houseNumber());
        }
        page.locator("[data-test='proceed-3']").click();
        return new PaymentPage(page);
    }
}
