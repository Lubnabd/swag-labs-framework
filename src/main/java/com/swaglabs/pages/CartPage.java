
package com.swaglabs.pages;

import io.qameta.allure.Step;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private final By cartItems =
            By.className("cart_item");

    private final By itemName =
            By.className("inventory_item_name");

    private final By removeButton =
            By.cssSelector("button[data-test^='remove']");

    private final By continueShoppingButton =
            By.id("continue-shopping");

    private final By checkoutButton =
            By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read all shopping cart item names")
    public List<String> getItemNames() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        checkoutButton)
        );

        List<WebElement> items =
                driver.findElements(cartItems);

        List<String> names = new ArrayList<>();

        for (WebElement item : items) {

            names.add(
                    item.findElement(itemName).getText()
            );
        }

        return names;
    }

    @Step("Remove {name} from the shopping cart")
    public void remove(String name) {

        List<WebElement> items = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        cartItems)
        );

        for (WebElement item : items) {

            String currentName =
                    item.findElement(itemName).getText();

            if (currentName.equals(name)) {

                WebElement button =
                        item.findElement(removeButton);

                wait.until(
                        ExpectedConditions.elementToBeClickable(button)
                ).click();

                return;
            }
        }

        throw new NoSuchElementException(
                "Cart item not found: " + name
        );
    }

    @Step("Return to the products page")
    public ProductsPage continueShopping() {

        click(continueShoppingButton);

        return new ProductsPage(driver);
    }

    @Step("Proceed to checkout")
    public CheckoutInfoPage checkout() {

        click(checkoutButton);

        return new CheckoutInfoPage(driver);
    }
}
