
package com.frugaltesting.tests;

import com.frugaltesting.base.BaseTest;
import com.frugaltesting.pages.LoginPage;
import com.frugaltesting.utils.LoginDataProvider;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;

@Listeners(ScreenshotListener.class)
public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
    public void loginDataDrivenTest(
            String username,
            String password,
            boolean expectedSuccess) {

        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.login(username, password);

        if (expectedSuccess) {

            Assert.assertEquals(
                    driver.getCurrentUrl(),
                    "https://www.saucedemo.com/inventory.html"
            );
            Assert.assertEquals(
                    driver.getTitle(),
                    "Swag Labs"
            );

        } else {

            Assert.assertTrue(
                    loginPage.getErrorMessage().contains("Epic sadface:")
            );
        }
    }
}
