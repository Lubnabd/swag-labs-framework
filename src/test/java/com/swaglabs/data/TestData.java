package com.swaglabs.data;

import com.swaglabs.config.Config;
import org.testng.annotations.DataProvider;
import java.util.Map;

public class TestData {

    public static final String STANDARD_USER = "standard_user";

    public static final String INVENTORY_URL = "inventory.html";

    public static final String BACKPACK =
            "Sauce Labs Backpack";

    public static final String BIKE_LIGHT =
            "Sauce Labs Bike Light";

    public static final String ONESIE =
            "Sauce Labs Onesie";

    public static final int CART_COUNT_BEFORE_REMOVAL = 3;

    public static final int CART_COUNT_AFTER_REMOVAL = 2;

    @DataProvider(name = "loginErrors", parallel = true)
    public static Object[][] loginErrors() {

        return new Object[][] {

                {"", "",
                        "Epic sadface: Username is required"},

                {STANDARD_USER, "",
                        "Epic sadface: Password is required"},

                {STANDARD_USER, "wrong_pass",
                        "Epic sadface: Username and password do not match any user in this service"},

                {"locked_out_user", Config.PASSWORD,
                        "Epic sadface: Sorry, this user has been locked out."}
        };
    }

    public static final int EXPECTED_PRODUCT_COUNT = 6;

    public static final String PROBLEM_USER = "problem_user";

    public static final Map<String, Double> EXPECTED_PRODUCTS =
            Map.of(
                    "Sauce Labs Backpack", 29.99,
                    "Sauce Labs Bike Light", 9.99,
                    "Sauce Labs Bolt T-Shirt", 15.99,
                    "Sauce Labs Fleece Jacket", 49.99,
                    "Sauce Labs Onesie", 7.99,
                    "Test.allTheThings() T-Shirt (Red)", 15.99
            );

    public static final String NAME_ASC = "Name (A to Z)";
    public static final String NAME_DESC = "Name (Z to A)";
    public static final String PRICE_ASC = "Price (low to high)";
    public static final String PRICE_DESC = "Price (high to low)";

    @DataProvider(name = "sortingData", parallel = true)
    public static Object[][] sortingData() {

        return new Object[][] {
                {NAME_ASC},
                {NAME_DESC},
                {PRICE_ASC},
                {PRICE_DESC}
        };
    }

    @DataProvider(name = "imageUsers", parallel = true)
    public static Object[][] imageUsers() {

        return new Object[][] {
                {STANDARD_USER},
                {PROBLEM_USER}
        };
    }

    public static final String FIRST_NAME = "Sara";

    public static final String LAST_NAME = "Ali";

    public static final String POSTAL_CODE = "11118";

    public static final String ORDER_CONFIRMATION =
            "Thank you for your order!";

    @DataProvider(name = "checkoutErrors", parallel = true)
    public static Object[][] checkoutErrors() {

        return new Object[][] {

                {
                        "", "", "",
                        "Error: First Name is required"
                },

                {
                        FIRST_NAME, "", "",
                        "Error: Last Name is required"
                },

                {
                        FIRST_NAME, LAST_NAME, "",
                        "Error: Postal Code is required"
                }
        };
    }


}
