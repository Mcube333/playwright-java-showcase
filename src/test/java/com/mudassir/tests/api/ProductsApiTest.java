package com.mudassir.tests.api;

import com.fasterxml.jackson.databind.JsonNode;
import com.mudassir.framework.api.ApiResult;
import com.mudassir.tests.base.BaseApiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.util.stream.StreamSupport;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("API - Products")
public class ProductsApiTest extends BaseApiTest {

    @Test(groups = {"smoke", "api"}, description = "Products list returns products with a complete schema")
    public void productsListHasCompleteSchema() {
        ApiResult result = api().getAllProducts();

        assertThat(result.httpStatus()).isEqualTo(200);
        JsonNode products = result.body().path("data");
        assertThat(products.isArray()).isTrue();
        assertThat(products.size()).isPositive();

        for (JsonNode product : products) {
            assertThat(product.path("id").asText()).as("id in %s", product).isNotBlank();
            assertThat(product.path("name").asText()).as("name in %s", product).isNotBlank();
            assertThat(product.path("price").asDouble()).as("price in %s", product).isPositive();
            assertThat(product.path("brand").path("name").asText()).as("brand in %s", product).isNotBlank();
            assertThat(product.path("category").path("name").asText()).as("category in %s", product).isNotBlank();
        }
    }

    @Test(groups = {"regression", "api"}, description = "Product ids are unique")
    public void productIdsAreUnique() {
        JsonNode products = api().getAllProducts().body().path("data");
        long distinct = StreamSupport.stream(products.spliterator(), false)
                .map(p -> p.path("id").asText())
                .distinct()
                .count();
        assertThat(distinct).isEqualTo(products.size());
    }

    @Test(groups = {"regression", "api"}, description = "POST to products without required fields returns 422")
    public void postToProductsWithoutPayloadIsRejected() {
        ApiResult result = api().postToProducts();

        assertThat(result.httpStatus()).isEqualTo(422);
        assertThat(result.body().has("name")).isTrue();
    }

    @Test(groups = {"regression", "api"}, description = "Brands list returns brands")
    public void brandsListReturnsBrands() {
        ApiResult result = api().getAllBrands();

        assertThat(result.httpStatus()).isEqualTo(200);
        assertThat(result.body().isArray()).isTrue();
        assertThat(result.body().size()).isPositive();
    }

    @Test(groups = {"regression", "api"}, description = "Search returns products for a valid term")
    public void searchReturnsProducts() {
        ApiResult result = api().searchProduct("Pliers");

        assertThat(result.httpStatus()).isEqualTo(200);
        assertThat(result.body().path("data").size()).isPositive();
    }

    @Test(groups = {"regression", "api"}, description = "Search without query param returns empty results")
    public void searchWithoutParamReturnsEmpty() {
        ApiResult result = api().searchProductWithoutParam();

        assertThat(result.httpStatus()).isEqualTo(200);
        assertThat(result.body().path("total").asInt()).isZero();
    }
}
