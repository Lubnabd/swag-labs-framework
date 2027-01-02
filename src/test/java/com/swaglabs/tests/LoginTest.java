
package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.data.TestData;
import com.swaglabs.pages.LoginPage;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Login")
public class LoginTest extends BaseTest {

    @Severity(SeverityLevel.BLOCKER)
    @Test(
            groups = "smoke",
            description = "Verify successful login with valid credentials"
    )
    public void validLogin() {

        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.loginAs(TestData.STANDARD_USER);

        Assert.assertTrue(
                getDriver().getCurrentUrl()
                        .contains(TestData.INVENTORY_URL),
                "Successful login did not redirect to inventory page"
        );
    }

    @Severity(SeverityLevel.CRITICAL)
    @Test(
            groups = "regression",
            dataProvider = "loginErrors",
            dataProviderClass = TestData.class,
            description = "Verify error messages for invalid login credentials"
    )
    public void loginErrors(String username,
                            String password,
                            String expectedError) {

        LoginPage loginPage = new LoginPage(getDriver());

        String actualError =
                loginPage.loginExpectingError(username, password);

        Assert.assertEquals(
                actualError,
                expectedError,
                "Incorrect login error for user: " + username
        );
    }
}