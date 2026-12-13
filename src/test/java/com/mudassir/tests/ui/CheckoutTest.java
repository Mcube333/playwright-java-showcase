package com.mudassir.tests.ui;

import com.mudassir.framework.data.TestUser;
import com.mudassir.framework.pages.CartPage;
import com.mudassir.framework.pages.CheckoutPage;
import com.mudassir.framework.pages.HomePage;
import com.mudassir.framework.pages.LoginPage;
import com.mudassir.framework.pages.PaymentPage;
import com.mudassir.framework.pages.ProductsPage;
import com.mudassir.tests.base.BaseUiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Feature("Checkout & Payment")
public class CheckoutTest extends BaseUiTest {

    @Test(groups = {"smoke", "ui"}, description = "Logged-in user can place an order end to end")
    public void loggedInUserCanPlaceOrder() {
        TestUser user = createUserViaApi(); // API setup, UI verification
        HomePage home = new LoginPage(page()).open().login(user.email(), user.password());
        assertThat(home.loggedInAs()).containsText(user.fullName());

        CartPage cart = home.goToProducts()
                .viewInStockProduct(0)
                .addToCartWithQuantity(1);

        CheckoutPage checkout = cart.proceedToCheckout().proceedAsLoggedInUser();
        // Toolshop's async postcode lookup may overwrite street/city/state, so assert postal_code & country
        assertThat(page().locator("[data-test='postal_code']")).hasValue(user.postalCode());
        assertThat(page().locator("[data-test='country']")).hasValue(user.country());

        PaymentPage payment = checkout.confirmAddress(user).payWithCashOnDelivery();
        assertThat(payment.orderConfirmation()).containsText("Thanks for your order!");
    }

    @Test(groups = {"regression", "ui"}, description = "Guest is prompted to sign in or continue as guest at checkout")
    public void guestIsAskedToLoginAtCheckout() {
        CartPage cart = new ProductsPage(page()).open()
                .viewInStockProduct(0)
                .addToCartWithQuantity(1);
        cart.proceedToCheckout();

        assertThat(cart.loginPromptSubmit()).isVisible();
        assertThat(page().locator("[data-test='register-link']")).isVisible();
    }
}
