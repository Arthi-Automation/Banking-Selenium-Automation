package com.banking.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import com.banking.automation.base.BaseTest;
import com.banking.automation.pages.LoginPage;

public class LoginTest extends BaseTest {

    // Demo account credentials
    private static final String VALID_USERNAME = "hardik riyan";
    private static final String VALID_PASSWORD = "1234567890";

    // Valid login test
    @Test
    public void verifyValidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(VALID_USERNAME, VALID_PASSWORD);

        Assert.assertTrue(
            loginPage.isLogoutDisplayed(),
            "Login failed!"
        );

        System.out.println("Login successful!");
    }

    // TestNG DataProvider
    @DataProvider(name = "invalidLoginData")
    public Object[][] getInvalidLoginData() {

        return new Object[][] {

            {"wrong_user", "wrong_password"},

            {VALID_USERNAME, "wrong_password"},

            {"wrong_user", VALID_PASSWORD},

            {"", VALID_PASSWORD},

            {VALID_USERNAME, ""},

            {"", ""}
        };
    }

    // Negative login test
    @Test(dataProvider = "invalidLoginData")
    public void verifyInvalidLogin(
            String username,
            String password) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        String actualMessage =
            loginPage.getLoginErrorMessage();

        System.out.println("Login error: " + actualMessage);

        Assert.assertTrue(
            actualMessage.contains("Error!"),
            "Expected login error was not displayed!"
        );

        System.out.println("Negative login test passed!");
    }
}