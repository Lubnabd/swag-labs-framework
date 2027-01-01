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
}