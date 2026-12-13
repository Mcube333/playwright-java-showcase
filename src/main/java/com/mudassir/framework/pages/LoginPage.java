package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class LoginPage extends BasePage {

    public LoginPage(Page page) {
        super(page);
    }

    @Step("Open login page")
    public LoginPage open() {
        navigate(page, "/auth/login");
        return this;
    }

    @Step("Log in as {email}")
    public HomePage login(String email, String password) {
        page.locator("[data-test='email']").fill(email);
        page.locator("[data-test='password']").fill(password);
        page.locator("[data-test='login-submit']").click();
        return new HomePage(page);
    }

    @Step("Go to register page")
    public SignupPage goToRegister() {
        page.locator("[data-test='register-link']").click();
        return new SignupPage(page);
    }

    public Locator loginButton() {
        return page.locator("[data-test='login-submit']");
    }

    public Locator loginError() {
        return page.locator("[data-test='login-error']");
    }
}
