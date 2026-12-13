package com.mudassir.tests.ui;

import com.mudassir.framework.data.TestUser;
import com.mudassir.framework.pages.HomePage;
import com.mudassir.framework.pages.LoginPage;
import com.mudassir.framework.pages.SignupPage;
import com.mudassir.tests.base.BaseUiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Feature("Login")
public class LoginTest extends BaseUiTest {

    @Test(groups = {"smoke", "ui"}, description = "Registered user can log in and log out")
    public void registeredUserCanLoginAndLogout() {
        TestUser user = createUserViaApi();
        HomePage home = new LoginPage(page()).open().login(user.email(), user.password());
        assertThat(home.loggedInAs()).containsText(user.fullName());

        LoginPage loginPage = home.logout();
        assertThat(loginPage.loginButton()).isVisible();
        assertThat(loginPage.loggedInAs()).isHidden();
    }

    @Test(groups = {"regression", "ui"}, description = "Wrong password shows an error and does not log in")
    public void wrongPasswordShowsError() {
        TestUser user = createUserViaApi();
        LoginPage loginPage = new LoginPage(page()).open();
        loginPage.login(user.email(), "Wrong-" + user.password());

        assertThat(loginPage.loginError()).containsText("Invalid email or password");
        assertThat(loginPage.loggedInAs()).isHidden();
    }

    @Test(groups = {"regression", "ui"}, description = "Signing up with an existing email is rejected")
    public void existingEmailCannotSignUpAgain() {
        TestUser user = createUserViaApi();
        SignupPage signup = new SignupPage(page()).open();
        signup.register(user);

        assertThat(signup.registerError()).containsText("A customer with this email address already exists.");
    }
}
