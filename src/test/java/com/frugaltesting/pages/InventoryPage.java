
package com.frugaltesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By inventoryTitle = By.className("title");
    private By cartBadge = By.className("shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryTitle))
                .getText();
    }

    public void addProductToCart(String productName) {
        By addButton = By.xpath(
                "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button"
        );

        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }
}
