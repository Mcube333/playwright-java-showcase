package com.mudassir.framework.pages;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class HomePage extends BasePage {

    public HomePage(Page page) {
        super(page);
    }

    @Step("Open home page")
    public HomePage open() {
        navigate(page, "/");
        return this;
    }
}
