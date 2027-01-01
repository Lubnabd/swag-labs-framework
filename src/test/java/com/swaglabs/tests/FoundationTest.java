package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FoundationTest extends BaseTest {

    @Test
    public void verifyBrowserLaunch() {

        Assert.assertEquals(
                getDriver().getTitle(),
                "Swag Labs"
        );
    }
}