package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.data.TestData;
import com.swaglabs.model.Product;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Feature("Products")
public class ProductsTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Test(
            groups = "smoke",
            description = "Verify catalog product names and prices"
    )
    public void catalogMatches() {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        List<Product> products = productsPage.getProducts();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                products.size(),
                TestData.EXPECTED_PRODUCT_COUNT,
                "Incorrect number of products"
        );

        Set<String> actualNames = new HashSet<>();

        for (Product product : products) {

            actualNames.add(product.getName());

            Double expectedPrice =
                    TestData.EXPECTED_PRODUCTS.get(product.getName());

            softAssert.assertNotNull(
                    expectedPrice,
                    "Unexpected product: " + product.getName()
            );

            if (expectedPrice != null) {

                softAssert.assertEquals(
                        product.getPrice(),
                        expectedPrice.doubleValue(),
                        "Incorrect price for " + product.getName()
                );
            }
        }

        softAssert.assertEquals(
                actualNames,
                TestData.EXPECTED_PRODUCTS.keySet(),
                "Catalog product names do not match"
        );

        softAssert.assertAll();
    }

    @Severity(SeverityLevel.NORMAL)
    @Test(
            groups = "regression",
            dataProvider = "sortingData",
            dataProviderClass = TestData.class,
            description = "Verify product sorting"
    )
    public void sorting(String option) {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.sortBy(option);

        List<Product> actualProducts =
                productsPage.getProducts();

        List<Product> expectedProducts =
                new ArrayList<>(actualProducts);

        Comparator<Product> comparator;

        switch (option) {

            case TestData.NAME_ASC:
                comparator =
                        Comparator.comparing(Product::getName);
                break;

            case TestData.NAME_DESC:
                comparator =
                        Comparator.comparing(Product::getName)
                                .reversed();
                break;

            case TestData.PRICE_ASC:
                comparator =
                        Comparator.comparingDouble(Product::getPrice);
                break;

            case TestData.PRICE_DESC:
                comparator =
                        Comparator.comparingDouble(Product::getPrice)
                                .reversed();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unknown sorting option: " + option
                );
        }

        expectedProducts.sort(comparator);

        Assert.assertEquals(
                actualProducts,
                expectedProducts,
                "Incorrect sorting for: " + option
        );
    }

    @Severity(SeverityLevel.MINOR)
    @Test(
            groups = "regression",
            dataProvider = "imageUsers",
            dataProviderClass = TestData.class,
            description = "Verify that every product has a unique image"
    )
    public void productImages(String user) {

        ProductsPage productsPage =
                new LoginPage(getDriver()).loginAs(user);

        List<String> sources =
                productsPage.getImageSources();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                sources.size(),
                TestData.EXPECTED_PRODUCT_COUNT,
                "Incorrect number of images for user: " + user
        );

        Set<String> uniqueSources = new HashSet<>();

        for (String source : sources) {

            softAssert.assertTrue(
                    uniqueSources.add(source),
                    "User: " + user
                            + " has repeated image source: "
                            + source
            );
        }

        softAssert.assertAll();
    }
}