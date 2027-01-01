
package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.pages.LoginPage;
import com.swaglabs.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class LoginTest extends BaseTest {

    @Test
    public void testSuccessfulLogin() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(getDriver());

        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
                {"invalid_user", "wrong_password",
                        "Epic sadface: Username and password do not match any user in this service"},

                {"locked_out_user", "secret_sauce",
                        "Epic sadface: Sorry, this user has been locked out."},

                {"", "secret_sauce",
                        "Epic sadface: Username is required"},

                {"standard_user", "",
                        "Epic sadface: Password is required"},

                {"", "",
                        "Epic sadface: Username is required"}
        };
    }

    @Test(dataProvider = "invalidLoginData")
    public void testInvalidLogin(String username,
                                 String password,
                                 String expectedError) {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(username, password);

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                expectedError
        );
    }
}