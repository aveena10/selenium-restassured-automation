
package com.frugaltesting.tests;

import com.frugaltesting.base.BaseTest;
import com.frugaltesting.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;
@Listeners(ScreenshotListener.class)
public class LoginNegativeTest extends BaseTest {

    @Test
    public void lockedOutUserTest() {

        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out."
        );
    }

    @Test
    public void incorrectPasswordTest() {

        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.login("standard_user", "wrong_password");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }
}
