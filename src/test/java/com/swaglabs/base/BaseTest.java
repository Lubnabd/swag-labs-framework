package com.swaglabs.base;

import com.swaglabs.factory.DriverFactory;
import com.swaglabs.utils.ConfigReader;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = DriverFactory.createDriver();

        driver.get(
                ConfigReader.getProperty("baseUrl")
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}

