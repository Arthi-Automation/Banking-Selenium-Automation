package com.banking.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.banking.automation.base.BaseTest;

public class BrowserLaunchTest extends BaseTest {

    @Test
    public void verifyBankingApplicationLaunch() {

        String actualUrl = driver.getCurrentUrl();

        System.out.println("Current URL: " + actualUrl);

        Assert.assertTrue(
            actualUrl.contains("parabank"),
            "Banking application was not opened!"
        );

        System.out.println("Banking application launched successfully");
    }
}