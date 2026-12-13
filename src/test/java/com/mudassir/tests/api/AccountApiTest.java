package com.mudassir.tests.api;

import com.mudassir.framework.api.ApiResult;
import com.mudassir.framework.data.TestUser;
import com.mudassir.framework.data.UserFactory;
import com.mudassir.tests.base.BaseApiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("API - Account")
public class AccountApiTest extends BaseApiTest {

    @Test(groups = {"smoke", "api"}, description = "Account lifecycle: register, login, read profile with JWT")
    public void accountLifecycle() {
        TestUser user = UserFactory.newUser();

        ApiResult created = api().register(user);
        assertThat(created.httpStatus()).isEqualTo(201);
        assertThat(created.body().path("email").asText()).isEqualTo(user.email());

        ApiResult login = api().login(user.email(), user.password());
        assertThat(login.httpStatus()).isEqualTo(200);
        String token = login.body().path("access_token").asText();
        assertThat(token).isNotBlank();

        ApiResult me = api().getMe(token);
        assertThat(me.httpStatus()).isEqualTo(200);
        assertThat(me.body().path("email").asText()).isEqualTo(user.email());
        assertThat(me.body().path("first_name").asText()).isEqualTo(user.firstName());
        assertThat(me.body().path("last_name").asText()).isEqualTo(user.lastName());
    }

    @Test(groups = {"regression", "api"}, description = "Duplicate email cannot create a second account")
    public void duplicateEmailIsRejected() {
        TestUser user = UserFactory.newUser();
        assertThat(api().register(user).httpStatus()).isEqualTo(201);

        ApiResult duplicate = api().register(user);
        assertThat(duplicate.httpStatus()).isEqualTo(409);
        assertThat(duplicate.body().path("email").toString()).contains("already exists");
    }

    @Test(groups = {"regression", "api"}, description = "Unknown user cannot log in")
    public void unknownUserLoginReturns401() {
        TestUser stranger = UserFactory.newUser();
        ApiResult result = api().login(stranger.email(), stranger.password());

        assertThat(result.httpStatus()).isEqualTo(401);
        assertThat(result.error()).isEqualTo("Unauthorized");
    }

    @Test(groups = {"regression", "api"}, description = "Login without email returns 401")
    public void loginWithoutEmailIsRejected() {
        ApiResult result = api().loginWithoutEmail("anything");

        assertThat(result.httpStatus()).isEqualTo(401);
        assertThat(result.error()).contains("Invalid login request");
    }
}
