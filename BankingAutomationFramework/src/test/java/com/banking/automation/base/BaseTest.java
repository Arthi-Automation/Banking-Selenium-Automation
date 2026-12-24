package com.banking.automation.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    protected WebDriver driver;

    // Launch browser before every test
    @BeforeMethod
    public void setup() {

        System.out.println("Launching Chrome Browser");

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        System.out.println("Banking application opened");
    }

    // Close browser after every test
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            System.out.println("Browser closed successfully");
        }
    }
}