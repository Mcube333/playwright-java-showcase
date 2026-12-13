package com.mudassir.tests.ui;

import com.mudassir.framework.api.ApiResult;
import com.mudassir.framework.pages.ProductDetailsPage;
import com.mudassir.framework.pages.ProductsPage;
import com.mudassir.tests.base.BaseUiTest;
import io.qameta.allure.Feature;
import org.assertj.core.api.Assertions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.mudassir.framework.utils.PriceUtils.parseCents;

@Feature("Products & Search")
public class ProductsTest extends BaseUiTest {

    @Test(groups = {"smoke", "ui"}, description = "Products page lists the first page of products returned by the API")
    public void productsPageMatchesApiCatalogue() {
        ApiResult apiProducts = api().getAllProducts();
        int expected = apiProducts.body().path("data").size();

        ProductsPage products = new ProductsPage(page()).open();
        assertThat(products.productCards()).hasCount(expected);
    }

    @DataProvider(name = "searchTerms", parallel = true)
    public Object[][] searchTerms() {
        return new Object[][]{{"Pliers"}, {"Hammer"}, {"Saw"}};
    }

    @Test(dataProvider = "searchTerms", groups = {"regression", "ui"},
            description = "Search shows the same number of results as the search API")
    public void searchResultsMatchApi(String term) {
        int expected = api().searchProduct(term).body().path("data").size();
        Assertions.assertThat(expected).as("API results for '%s'", term).isPositive();

        ProductsPage products = new ProductsPage(page()).open().search(term);
        assertThat(products.productCards()).hasCount(expected);
    }

    @Test(groups = {"regression", "ui"}, description = "Product details page shows name, price, category and brand")
    public void productDetailsShowsKeyInformation() {
        ProductsPage products = new ProductsPage(page()).open();
        String listedName = products.nameOf(0);
        int listedPriceCents = parseCents(products.priceOf(0));

        ProductDetailsPage details = products.viewProduct(0);
        assertThat(details.name()).hasText(listedName);
        Assertions.assertThat(parseCents(details.price().innerText())).isEqualTo(listedPriceCents);
        assertThat(details.description()).isVisible();
        assertThat(details.badges()).hasCount(2);
    }
}
