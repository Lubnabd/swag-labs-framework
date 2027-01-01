package com.swaglabs.pages;

import com.swaglabs.model.Product;
import com.swaglabs.utils.PriceReader;
import io.qameta.allure.Step;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.NoSuchElementException;

public class ProductsPage extends BasePage {

    private final By productItems =
            By.className("inventory_item");

    private final By productName =
            By.className("inventory_item_name");

    private final By productPrice =
            By.className("inventory_item_price");

    private final By sortDropdown =
            By.className("product_sort_container");

    private final By productImages =
            By.cssSelector(".inventory_item_img img");

    private final By addToCartButton =
            By.cssSelector("button[data-test^='add-to-cart']");

    private final By cartBadge =
            By.className("shopping_cart_badge");

    private final By cartLink =
            By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read all products from the catalog")
    public List<Product> getProducts() {

        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        productItems)
        );

        List<Product> products = new ArrayList<>();

        for (WebElement card : cards) {

            String name = card.findElement(productName).getText();

            double price = PriceReader.read(
                    card.findElement(productPrice).getText()
            );

            products.add(new Product(name, price));
        }

        return products;
    }

    @Step("Sort products by {visibleText}")
    public void sortBy(String visibleText) {

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(sortDropdown)
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText(visibleText);
    }

    @Step("Read all product image sources")
    public List<String> getImageSources() {

        List<WebElement> images = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        productImages)
        );

        List<String> sources = new ArrayList<>();

        for (WebElement image : images) {
            sources.add(image.getAttribute("src"));
        }

        return sources;
    }


    @Step("Add {name} to the shopping cart")
    public void addToCart(String name) {

        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        productItems)
        );

        for (WebElement card : cards) {

            String currentName =
                    card.findElement(productName).getText();

            if (currentName.equals(name)) {

                WebElement button =
                        card.findElement(addToCartButton);

                wait.until(
                        ExpectedConditions.elementToBeClickable(button)
                ).click();

                return;
            }
        }

        throw new NoSuchElementException(
                "Product not found: " + name
        );
    }

    @Step("Read shopping cart badge count")
    public int getCartBadgeCount() {

        List<WebElement> badges =
                driver.findElements(cartBadge);

        if (badges.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(text(cartBadge));
    }

    @Step("Open the shopping cart")
    public CartPage openCart() {

        click(cartLink);

        return new CartPage(driver);
    }
}