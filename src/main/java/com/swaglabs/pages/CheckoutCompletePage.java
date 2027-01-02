
package com.swaglabs.pages;

import io.qameta.allure.Step;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    private final By completeHeader =
            By.className("complete-header");

    private final By backHomeButton =
            By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    @Step("Read order confirmation header")
    public String getHeader() {

        return text(completeHeader);
    }

    @Step("Return to products after completing order")
    public ProductsPage backHome() {

        click(backHomeButton);

        return new ProductsPage(driver);
    }
}