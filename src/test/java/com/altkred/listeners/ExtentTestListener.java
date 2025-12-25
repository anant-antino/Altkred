package com.altkred.listeners;

import com.altkred.utils.ExtentManager;
import com.aventstack.extentreports.Status;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

// Note: IAnnotationTransformer is already here, but we need its implementation.
public class ExtentTestListener implements ITestListener, IAnnotationTransformer {
    
    // --- ITestListener Methods (For Extent Reports) ---

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // We will update the logic here to check for retries later (see explanation)
        ExtentManager.getTest().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentManager.getTest().log(Status.FAIL, "Test failed: " + result.getThrowable());

        // Optionally attach screenshot path if you capture it
        // ExtentManager.getTest().addScreenCaptureFromPath("path/to/screenshot.png");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.getTest().log(Status.SKIP, "Test skipped: " + result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }
    
    // --- IAnnotationTransformer Method (For Global Retry) ---
    
    @Override
    public void transform(ITestAnnotation annotation, Class testClass, 
                          Constructor testConstructor, Method testMethod) {
        
        // This is the key line: Apply the separate RetryAnalyzer class globally.
        annotation.setRetryAnalyzer(RetryAnalyzer.class); 
    }
    
    // Remaining ITestListener methods (onStart, onFinish) are omitted for brevity 
    // but should be present if needed.

}