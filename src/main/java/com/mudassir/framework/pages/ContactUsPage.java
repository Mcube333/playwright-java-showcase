package com.mudassir.framework.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import java.nio.file.Path;

public class ContactUsPage extends BasePage {

    public ContactUsPage(Page page) {
        super(page);
    }

    @Step("Open contact page")
    public ContactUsPage open() {
        navigate(page, "/contact");
        return this;
    }

    @Step("Submit contact form for {email}")
    public ContactUsPage submit(String firstName, String lastName, String email,
                                String subject, String message, Path attachment) {
        page.locator("[data-test='first-name']").fill(firstName);
        page.locator("[data-test='last-name']").fill(lastName);
        page.locator("[data-test='email']").fill(email);
        page.locator("[data-test='subject']").selectOption(subject);
        page.locator("[data-test='message']").fill(message);
        if (attachment != null) {
            page.locator("[data-test='attachment']").setInputFiles(attachment);
        }
        page.locator("[data-test='contact-submit']").click();
        return this;
    }

    public Locator successMessage() {
        return page.locator(".alert-success");
    }
}
