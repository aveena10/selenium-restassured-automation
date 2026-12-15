
package com.frugaltesting.tests;

import com.frugaltesting.base.BaseTest;
import com.frugaltesting.pages.LoginPage;
import com.frugaltesting.pages.InventoryPage;
import com.frugaltesting.pages.CartPage;
import com.frugaltesting.pages.CheckoutPage;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;
import java.util.Arrays;
import java.util.List;
@Listeners(ScreenshotListener.class)
public class CartCheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() {

        LoginPage login = new LoginPage(driver, wait);
        InventoryPage inventory = new InventoryPage(driver, wait);
        CartPage cart = new CartPage(driver, wait);
        CheckoutPage checkout = new CheckoutPage(driver, wait);

        login.login("standard_user", "secret_sauce");

        inventory.addProductToCart("Sauce Labs Backpack");
        inventory.addProductToCart("Sauce Labs Bike Light");

        Assert.assertEquals(inventory.getCartBadgeCount(), "2");

        inventory.openCart();

        List<String> expectedNames = Arrays.asList(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light"
        );

        Assert.assertEquals(cart.getProductNames(), expectedNames);

        List<String> expectedPrices = Arrays.asList("$29.99", "$9.99");

        Assert.assertEquals(cart.getProductPrices(), expectedPrices);

        cart.clickCheckout();

        checkout.enterCustomerDetails("Aveena", "Gowd", "515001");
        checkout.clickContinue();

        double subtotal = checkout.getSubtotal();
        double tax = checkout.getTax();
        double total = checkout.getTotal();

        System.out.println("Subtotal: " + subtotal);
        System.out.println("Tax: " + tax);
        System.out.println("Total: " + total);

        Assert.assertEquals(subtotal, 39.98, 0.01);
        Assert.assertEquals(total, subtotal + tax, 0.01);

        checkout.clickFinish();

        Assert.assertEquals(
                checkout.getConfirmationMessage(),
                "Thank you for your order!"
        );
    }

    @Test
    public void emptyFirstNameCheckoutTest() {

        LoginPage login = new LoginPage(driver, wait);
        InventoryPage inventory = new InventoryPage(driver, wait);
        CartPage cart = new CartPage(driver, wait);
        CheckoutPage checkout = new CheckoutPage(driver, wait);

        login.login("standard_user", "secret_sauce");

        inventory.addProductToCart("Sauce Labs Backpack");
        inventory.openCart();

        cart.clickCheckout();

        checkout.enterCustomerDetails("", "Gowd", "515001");
        checkout.clickContinue();

        Assert.assertEquals(
                checkout.getErrorMessage(),
                "Error: First Name is required"
        );
    }
}
