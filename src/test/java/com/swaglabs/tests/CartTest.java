
package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.data.TestData;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;
import com.swaglabs.pages.CartPage;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

@Feature("Shopping Cart")
public class CartTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Test(
            groups = "regression",
            description = "Verify adding and removing shopping cart items"
    )
    public void addAndRemoveProducts() {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.BIKE_LIGHT);
        productsPage.addToCart(TestData.ONESIE);

        Assert.assertEquals(
                productsPage.getCartBadgeCount(),
                TestData.CART_COUNT_BEFORE_REMOVAL,
                "Incorrect cart badge before removal"
        );

        CartPage cartPage = productsPage.openCart();

        cartPage.remove(TestData.BIKE_LIGHT);

        List<String> itemNames = cartPage.getItemNames();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                itemNames.size(),
                TestData.CART_COUNT_AFTER_REMOVAL,
                "Incorrect number of remaining cart items"
        );

        softAssert.assertFalse(
                itemNames.contains(TestData.BIKE_LIGHT),
                "Bike Light was not removed"
        );

        softAssert.assertTrue(
                itemNames.contains(TestData.BACKPACK),
                "Backpack is missing from the cart"
        );

        softAssert.assertTrue(
                itemNames.contains(TestData.ONESIE),
                "Onesie is missing from the cart"
        );

        productsPage = cartPage.continueShopping();

        softAssert.assertEquals(
                productsPage.getCartBadgeCount(),
                TestData.CART_COUNT_AFTER_REMOVAL,
                "Incorrect cart badge after removal"
        );

        softAssert.assertAll();
    }
}
