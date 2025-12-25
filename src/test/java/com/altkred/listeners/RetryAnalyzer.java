package com.altkred.listeners; // Must match the listener package

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int count = 0;
    private static final int MAX_RETRY_COUNT = 0; // Retry 2 times (3 total attempts)

    @Override
    public boolean retry(ITestResult result) {
        if (count < MAX_RETRY_COUNT) {
            System.out.println("Retrying test " + result.getName() + 
                               " for the " + (count + 1) + " time.");
            count++;
            return true; // Indicates TestNG should retry the test
        }
        return false; // Indicates TestNG should stop retrying
    }
}