package com.testverse.parabank.base;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    // How many extra attempts a failed test gets. Change it with -Dretry.count=2
    private static final int MAX_RETRIES = Integer.getInteger("retry.count", 1);

    private int attempts = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (attempts < MAX_RETRIES) {
            attempts++;
            System.out.println("Retrying " + result.getMethod().getMethodName()
                    + " (attempt " + (attempts + 1) + ")");
            return true;
        }
        return false;
    }
}