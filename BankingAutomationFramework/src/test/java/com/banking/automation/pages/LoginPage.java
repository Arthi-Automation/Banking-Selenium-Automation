package com.banking.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    // 1. Web Element Locators
    By username = By.name("username");
    By password = By.name("password");
    By loginButton = By.cssSelector("input[value='Log In']");
    By logoutLink = By.linkText("Log Out");
    By errorPanel = By.id("rightPanel");

    // 2. Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Enter Username
    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    // 4. Enter Password
    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    // 5. Click Login Button
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // 6. Complete Login Operation
    public void login(String user, String pass) {

        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    // 7. Verify Successful Login
    public boolean isLogoutDisplayed() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(logoutLink)
        ).isDisplayed();
    }

    // 8. Get Login Error Message
    public String getLoginErrorMessage() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        wait.until(
            ExpectedConditions.textToBePresentInElementLocated(
                errorPanel, "Error!"
            )
        );

        return driver.findElement(errorPanel).getText();
    }
}