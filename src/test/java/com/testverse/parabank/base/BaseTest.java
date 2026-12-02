package com.testverse.parabank.base;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.testverse.parabank.config.ConfigReader;
import com.testverse.parabank.utils.DriverFactory;
import com.testverse.parabank.utils.ExtentManager;
import com.testverse.parabank.utils.ScreenshotUtil;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Arrays;

public class BaseTest {

    @BeforeMethod
    public void setUp(Method method, Object[] params) {
        // Name the report entry, e.g. "BillPayTest.payingBillReducesBalance [Gas Agency, ...]"
        String name = getClass().getSimpleName() + "." + method.getName();
        if (params.length > 0) {
            name += " " + Arrays.toString(params);
        }
        Test testAnnotation = method.getAnnotation(Test.class);
        String description = testAnnotation != null ? testAnnotation.description() : "";
        ExtentManager.startTest(name, description);

        DriverFactory.initDriver();
        DriverFactory.getDriver().get(ConfigReader.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        ExtentTest reportEntry = ExtentManager.getTest();
        try {
            if (result.getStatus() == ITestResult.SUCCESS) {
                reportEntry.pass("Test passed");
            } else if (result.getStatus() == ITestResult.FAILURE) {
                recordFailure(result, reportEntry);
            } else {
                reportEntry.skip("Test skipped or retried: " + result.getThrowable());
            }
        } catch (RuntimeException e) {
            System.out.println("Could not record result: " + e.getMessage());
        } finally {
            // Always close the browser, even if reporting failed.
            DriverFactory.quitDriver();
            ExtentManager.endTest();
        }
    }

    // Logs the error, saves a screenshot to screenshots/ and embeds it in the report.
    private void recordFailure(ITestResult result, ExtentTest reportEntry) {
        reportEntry.fail(result.getThrowable());

        WebDriver driver = DriverFactory.getDriver();
        String name = result.getTestClass().getRealClass().getSimpleName()
                + "_" + result.getMethod().getMethodName();
        Path saved = ScreenshotUtil.capture(driver, name);
        System.out.println("Screenshot saved: " + saved);

        String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        reportEntry.fail("Screenshot at failure",
                MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
    }

    @AfterSuite(alwaysRun = true)
    public void flushReport() {
        ExtentManager.flush();
    }
}

