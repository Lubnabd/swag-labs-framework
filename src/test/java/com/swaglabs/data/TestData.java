package com.swaglabs.data;

import com.swaglabs.config.Config;
import org.testng.annotations.DataProvider;

public class TestData {

    public static final String STANDARD_USER = "standard_user";

    public static final String INVENTORY_URL = "inventory.html";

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
}
