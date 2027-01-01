
package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

public class ProductsTest extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod
    public void loginBeforeTest() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("standard_user", "secret_sauce");

        productsPage = new ProductsPage(getDriver());
    }

    @Test
    public void testProductCount() {

        Assert.assertEquals(
                productsPage.getProductCount(),
                6,
                "Incorrect number of products displayed"
        );
    }

    @Test
    public void testProductNames() {

        List<String> expectedNames = List.of(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Onesie",
                "Test.allTheThings() T-Shirt (Red)"
        );

        List<String> actualNames = productsPage.getProductNames();

        Assert.assertEqualsNoOrder(
                actualNames.toArray(),
                expectedNames.toArray(),
                "Product names do not match"
        );
    }

    @Test
    public void testProductPrices() {

        Map<String, Double> expectedProducts = Map.of(
                "Sauce Labs Backpack", 29.99,
                "Sauce Labs Bike Light", 9.99,
                "Sauce Labs Bolt T-Shirt", 15.99,
                "Sauce Labs Fleece Jacket", 49.99,
                "Sauce Labs Onesie", 7.99,
                "Test.allTheThings() T-Shirt (Red)", 15.99
        );

        List<String> actualNames = productsPage.getProductNames();
        List<Double> actualPrices = productsPage.getProductPrices();

        Assert.assertEquals(actualNames.size(), actualPrices.size());

        Map<String, Double> actualProducts = new HashMap<>();

        for (int i = 0; i < actualNames.size(); i++) {
            actualProducts.put(
                    actualNames.get(i),
                    actualPrices.get(i)
            );
        }

        Assert.assertEquals(
                actualProducts,
                expectedProducts,
                "Product prices do not match"
        );
    }

    @Test
    public void testSortNamesAscending() {

        productsPage.sortProducts("Name (Z to A)");

        List<String> expectedNames =
                new ArrayList<>(productsPage.getProductNames());

        Collections.sort(expectedNames);

        productsPage.sortProducts("Name (A to Z)");

        List<String> actualNames = productsPage.getProductNames();

        Assert.assertEquals(
                actualNames,
                expectedNames,
                "Products are not sorted from A to Z"
        );
    }

    @Test
    public void testSortNamesDescending() {

        List<String> expectedNames =
                new ArrayList<>(productsPage.getProductNames());

        expectedNames.sort(Collections.reverseOrder());

        productsPage.sortProducts("Name (Z to A)");

        List<String> actualNames = productsPage.getProductNames();

        Assert.assertEquals(
                actualNames,
                expectedNames,
                "Products are not sorted from Z to A"
        );
    }

    @Test
    public void testSortPricesAscending() {

        List<Double> expectedPrices =
                new ArrayList<>(productsPage.getProductPrices());

        Collections.sort(expectedPrices);

        productsPage.sortProducts("Price (low to high)");

        List<Double> actualPrices = productsPage.getProductPrices();

        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Prices are not sorted from low to high"
        );
    }

    @Test
    public void testSortPricesDescending() {

        List<Double> expectedPrices =
                new ArrayList<>(productsPage.getProductPrices());

        expectedPrices.sort(Collections.reverseOrder());

        productsPage.sortProducts("Price (high to low)");

        List<Double> actualPrices = productsPage.getProductPrices();

        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Prices are not sorted from high to low"
        );
    }
}