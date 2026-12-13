package com.mudassir.tests.ui;

import com.mudassir.framework.pages.ContactUsPage;
import com.mudassir.tests.base.BaseUiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Feature("Contact")
public class ContactAndSubscriptionTest extends BaseUiTest {

    @Test(groups = {"regression", "ui"}, description = "Contact form with file attachment submits")
    public void contactFormWithAttachmentSubmits() throws IOException {
        // Toolshop requires uploaded contact attachments to be empty (0 bytes)
        Path attachment = Files.createTempFile("qa-attachment-", ".txt");

        ContactUsPage contact = new ContactUsPage(page()).open()
                .submit("QA", "Demo", "qa.demo@example.com", "webmaster",
                        "Submitted by the Playwright showcase suite for automated verification.", attachment);

        contact.successMessage().waitFor();
        assertThat(contact.successMessage())
                .containsText("Thanks for your message! We will contact you shortly.");
    }
}
