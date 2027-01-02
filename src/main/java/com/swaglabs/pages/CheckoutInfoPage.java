
package com.swaglabs.pages;

import io.qameta.allure.Step;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInfoPage extends BasePage {

    private final By firstNameInput =
            By.id("first-name");

    private final By lastNameInput =
            By.id("last-name");

    private final By postalCodeInput =
            By.id("postal-code");

    private final By continueButton =
            By.id("continue");

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    @Step("Fill checkout information")
    public void fill(String first, String last, String zip) {

        type(firstNameInput, first);
        type(lastNameInput, last);
        type(postalCodeInput, zip);
    }

    @Step("Continue to checkout overview")
    public CheckoutOverviewPage continueToOverview() {

        click(continueButton);

        return new CheckoutOverviewPage(driver);
    }

    @Step("Continue checkout and read validation error")
    public String continueExpectingError() {

        click(continueButton);

        return text(errorMessage);
    }
}
