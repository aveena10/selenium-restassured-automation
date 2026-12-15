
package com.frugaltesting.tests;

import com.frugaltesting.base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {

            WebDriver driver = ((BaseTest) testClass).getDriver();

            if (driver != null) {
                File screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

                String fileName = "screenshots"
                        + result.getName() + ".png";

                try {
                    Files.createDirectories(Paths.get("screenshots"));

                    Files.copy(
                            screenshot.toPath(),
                            Paths.get(fileName),
                            java.nio.file.StandardCopyOption.REPLACE_EXISTING
                    );

                    System.out.println("Screenshot saved: " + fileName);

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
