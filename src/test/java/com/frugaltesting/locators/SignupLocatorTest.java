
package com.frugaltesting.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.time.Duration;

public class SignupLocatorTest {

    WebDriver driver;
    WebDriverWait wait;

    // CSS Selectors
    By passwordCSS = By.cssSelector(
            "input[data-testid='password-input']");

    By submitCSS = By.cssSelector(
            "button[data-testid='signup-btn']");

    By errorCSS = By.cssSelector(
            "span.msg--error[role='alert']");

    // XPath Locators
    By passwordXPath = By.xpath(
            "//input[@data-testid='password-input']");

    By submitXPath = By.xpath(
            "//button[@data-testid='signup-btn']");

    By errorXPath = By.xpath(
            "//span[@role='alert']");

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(5));

        String filePath = Paths.get(
                        "src/test/resources/signup.html")
                .toAbsolutePath()
                .toUri()
                .toString();

        driver.get(filePath);
    }

    @Test
    public void verifySignupFormLocators() {

        // Check password field using CSS
        WebElement password1 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        passwordCSS));

        Assert.assertEquals(
                password1.getAttribute("type"), "password");

        // Check password field using XPath
        Assert.assertTrue(
                driver.findElement(passwordXPath).isDisplayed());

        // Check submit button using CSS
        WebElement submit1 = driver.findElement(submitCSS);

        Assert.assertEquals(
                submit1.getText(), "Create account");

        // Check submit button using XPath
        Assert.assertTrue(
                driver.findElement(submitXPath).isDisplayed());

        // Check error message using CSS
        WebElement error1 = driver.findElement(errorCSS);

        Assert.assertTrue(
                error1.getText().contains(
                        "Password must be at least 8 characters"));

        // Check error message using XPath
        Assert.assertTrue(
                driver.findElement(errorXPath).isDisplayed());

        System.out.println(
                "All CSS and XPath locators verified successfully!");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
