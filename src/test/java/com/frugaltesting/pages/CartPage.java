
package com.frugaltesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartTitle = By.className("title");
    private By cartItems = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String getCartTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle))
                .getText();
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems));

        return driver.findElements(cartItems)
                .stream()
                .map(element -> element.getText())
                .collect(Collectors.toList());
    }

    public List<String> getProductPrices() {
        By prices = By.className("inventory_item_price");

        wait.until(ExpectedConditions.visibilityOfElementLocated(prices));

        return driver.findElements(prices)
                .stream()
                .map(element -> element.getText())
                .collect(Collectors.toList());
    }


    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }
}
