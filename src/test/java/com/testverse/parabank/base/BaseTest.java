package com.testverse.parabank.base;

import com.testverse.parabank.config.ConfigReader;
import com.testverse.parabank.utils.DriverFactory;
import com.testverse.parabank.utils.ScreenshotUtil;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Path;

public class BaseTest {

    @BeforeMethod
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver().get(ConfigReader.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                String name = result.getTestClass().getRealClass().getSimpleName()
                        + "_" + result.getMethod().getMethodName();
                Path saved = ScreenshotUtil.capture(DriverFactory.getDriver(), name);
                System.out.println("Screenshot saved: " + saved);
            }
        } catch (RuntimeException e) {
            System.out.println("Could not take screenshot: " + e.getMessage());
        } finally {
            // Always close the browser, even if the screenshot failed.
            DriverFactory.quitDriver();
        }
    }
}