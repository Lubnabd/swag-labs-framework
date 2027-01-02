
package com.swaglabs.base;

import com.swaglabs.config.Config;
import com.swaglabs.factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    private final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        driver.set(DriverFactory.createDriver());

        getDriver().get(Config.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        try {
            if (getDriver() != null) {
                getDriver().quit();
            }
        } finally {
            driver.remove();
        }
    }
}

