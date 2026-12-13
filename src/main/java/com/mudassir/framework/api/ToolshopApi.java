package com.mudassir.framework.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import com.mudassir.framework.data.TestUser;
import io.qameta.allure.Step;

import java.util.LinkedHashMap;
import java.util.Map;

/** Thin client over the Practice Software Testing (Toolshop) REST API. */
public class ToolshopApi {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private final APIRequestContext request;

    public ToolshopApi(APIRequestContext request) {
        this.request = request;
    }

    @Step("API: GET products list")
    public ApiResult getAllProducts() {
        return parse(request.get("/products"));
    }

    @Step("API: POST products without required fields")
    public ApiResult postToProducts() {
        return parse(request.post("/products", RequestOptions.create().setData(Map.of())));
    }

    @Step("API: GET brands list")
    public ApiResult getAllBrands() {
        return parse(request.get("/brands"));
    }

    @Step("API: GET categories list")
    public ApiResult getAllCategories() {
        return parse(request.get("/categories"));
    }

    @Step("API: search products for '{term}'")
    public ApiResult searchProduct(String term) {
        return parse(request.get("/products/search",
                RequestOptions.create().setQueryParam("q", term)));
    }

    @Step("API: search products without query param")
    public ApiResult searchProductWithoutParam() {
        return parse(request.get("/products/search"));
    }

    @Step("API: register user {user.email}")
    public ApiResult register(TestUser user) {
        Map<String, Object> address = new LinkedHashMap<>();
        address.put("street", user.street());
        address.put("house_number", user.houseNumber());
        address.put("city", user.city());
        address.put("state", user.state());
        address.put("country", user.country());
        address.put("postal_code", user.postalCode());

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("first_name", user.firstName());
        payload.put("last_name", user.lastName());
        payload.put("dob", user.dob());
        payload.put("phone", user.phone());
        payload.put("email", user.email());
        payload.put("password", user.password());
        payload.put("address", address);

        return parse(request.post("/users/register", RequestOptions.create().setData(payload)));
    }

    @Step("API: login user {email}")
    public ApiResult login(String email, String password) {
        return parse(request.post("/users/login",
                RequestOptions.create().setData(Map.of("email", email, "password", password))));
    }

    @Step("API: login without email")
    public ApiResult loginWithoutEmail(String password) {
        return parse(request.post("/users/login",
                RequestOptions.create().setData(Map.of("password", password))));
    }

    @Step("API: GET current user profile")
    public ApiResult getMe(String bearerToken) {
        return parse(request.get("/users/me",
                RequestOptions.create().setHeader("Authorization", "Bearer " + bearerToken)));
    }

    private static ApiResult parse(APIResponse response) {
        String text = response.text();
        try {
            JsonNode json = (text == null || text.isBlank()) ? MAPPER.createObjectNode() : MAPPER.readTree(text);
            return new ApiResult(response.status(), json);
        } catch (Exception e) {
            throw new IllegalStateException("Non-JSON response (" + response.status() + "): " + text, e);
        }
    }
}
