package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.mudassir.framework.data.TestUser;
import io.qameta.allure.Step;

public class SignupPage extends BasePage {

    public SignupPage(Page page) {
        super(page);
    }

    @Step("Open registration page")
    public SignupPage open() {
        navigate(page, "/auth/register");
        return this;
    }

    @Step("Register account for {user.email}")
    public LoginPage register(TestUser user) {
        page.locator("[data-test='first-name']").fill(user.firstName());
        page.locator("[data-test='last-name']").fill(user.lastName());
        page.locator("[data-test='dob']").fill(user.dob());
        page.locator("[data-test='country']").selectOption(user.country());
        page.locator("[data-test='postal_code']").fill(user.postalCode());
        Locator houseNumber = page.locator("[data-test='house_number']");
        if (houseNumber.isVisible()) {
            houseNumber.fill(user.houseNumber());
        }
        page.locator("[data-test='street']").fill(user.street());
        page.locator("[data-test='city']").fill(user.city());
        page.locator("[data-test='state']").fill(user.state());
        page.locator("[data-test='phone']").fill(user.phone());
        page.locator("[data-test='email']").fill(user.email());
        page.locator("[data-test='password']").fill(user.password());
        page.locator("[data-test='register-submit']").click();
        return new LoginPage(page);
    }

    public Locator registerError() {
        return page.locator("[data-test='register-error']");
    }
}
