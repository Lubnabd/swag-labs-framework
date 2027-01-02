
package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.config.Config;
import com.swaglabs.data.TestData;
import com.swaglabs.utils.PriceReader;

import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;
import com.swaglabs.pages.CheckoutInfoPage;
import com.swaglabs.pages.CheckoutOverviewPage;
import com.swaglabs.pages.CheckoutCompletePage;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Feature("Checkout")
public class CheckoutTest extends BaseTest {

    @Severity(SeverityLevel.CRITICAL)
    @Test(
            groups = "regression",
            dataProvider = "checkoutErrors",
            dataProviderClass = TestData.class,
            description = "Verify required checkout field validation"
    )
    public void checkoutFormErrors(
            String first,
            String last,
            String zip,
            String expectedError) {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.addToCart(TestData.BACKPACK);

        CheckoutInfoPage infoPage =
                productsPage.openCart().checkout();

        infoPage.fill(first, last, zip);

        String actualError =
                infoPage.continueExpectingError();

        Assert.assertEquals(
                actualError,
                expectedError,
                "Incorrect checkout validation message"
        );
    }

    @Severity(SeverityLevel.BLOCKER)
    @Test(
            groups = "smoke",
            description = "Complete an order and validate checkout calculations"
    )
    public void fullOrder() {

        ProductsPage productsPage =
                new LoginPage(getDriver())
                        .loginAs(TestData.STANDARD_USER);

        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.BIKE_LIGHT);

        CheckoutInfoPage infoPage =
                productsPage.openCart().checkout();

        infoPage.fill(
                TestData.FIRST_NAME,
                TestData.LAST_NAME,
                TestData.POSTAL_CODE
        );

        CheckoutOverviewPage overviewPage =
                infoPage.continueToOverview();

        double expectedItemTotal = 0;

        for (double price : overviewPage.getItemPrices()) {

            expectedItemTotal += price;
        }

        expectedItemTotal =
                PriceReader.round2(expectedItemTotal);

        double actualItemTotal =
                overviewPage.getItemTotal();

        double actualTax =
                overviewPage.getTax();

        double actualTotal =
                overviewPage.getTotal();

        double expectedTax = PriceReader.round2(
                actualItemTotal * Config.TAX_RATE
        );

        double expectedTotal = PriceReader.round2(
                actualItemTotal + actualTax
        );

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                actualItemTotal,
                expectedItemTotal,
                "Incorrect item total"
        );

        softAssert.assertEquals(
                actualTax,
                expectedTax,
                "Incorrect tax calculation"
        );

        softAssert.assertEquals(
                actualTotal,
                expectedTotal,
                "Incorrect final total"
        );

        softAssert.assertAll();

        CheckoutCompletePage completePage =
                overviewPage.finish();

        Assert.assertEquals(
                completePage.getHeader(),
                TestData.ORDER_CONFIRMATION,
                "Order confirmation is incorrect"
        );
    }
}