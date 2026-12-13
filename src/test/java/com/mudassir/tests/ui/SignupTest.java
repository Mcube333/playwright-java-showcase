package com.mudassir.tests.ui;

import com.mudassir.framework.data.TestUser;
import com.mudassir.framework.data.UserFactory;
import com.mudassir.framework.pages.HomePage;
import com.mudassir.framework.pages.LoginPage;
import com.mudassir.framework.pages.SignupPage;
import com.mudassir.tests.base.BaseUiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Feature("Signup")
public class SignupTest extends BaseUiTest {

    @Test(groups = {"smoke", "ui"}, description = "New user can register through the UI and log in")
    public void newUserCanRegisterAndLogin() {
        TestUser user = UserFactory.newUser();

        SignupPage signup = new LoginPage(page()).open().goToRegister();
        LoginPage loginPage = signup.register(user);
        assertThat(loginPage.loginButton()).isVisible();

        HomePage home = loginPage.login(user.email(), user.password());
        assertThat(home.loggedInAs()).containsText(user.fullName());
    }
}
