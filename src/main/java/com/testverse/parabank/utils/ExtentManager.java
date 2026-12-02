package com.testverse.parabank.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.testverse.parabank.config.ConfigReader;

public class ExtentManager {

    private static final String REPORT_PATH = "reports/ParaBank-Report.html";

    private static ExtentReports extent;
    // One report entry per thread, so it works with parallel runs later.
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();

    private ExtentManager() {
    }

    public static synchronized ExtentReports getReports() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
            spark.config().setDocumentTitle("ParaBank Test Report");
            spark.config().setReportName("ParaBank Regression Suite");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", "ParaBank");
            extent.setSystemInfo("Browser", ConfigReader.browser());
            extent.setSystemInfo("Tester", "Vishal Parvatikar");
        }
        return extent;
    }

    public static void startTest(String name, String description) {
        CURRENT_TEST.set(getReports().createTest(name, description));
    }

    public static ExtentTest getTest() {
        return CURRENT_TEST.get();
    }

    public static void endTest() {
        CURRENT_TEST.remove();
    }

    // Writes everything to the HTML file. Called once, after all tests.
    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}