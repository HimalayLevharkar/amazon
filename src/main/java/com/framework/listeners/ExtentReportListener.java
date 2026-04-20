package com.framework.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * ExtentReportListener Class - Listener for ExtentReport integration
 * This listener hooks into TestNG execution to generate ExtentReport
 * 
 * Note: This is a placeholder class for ExtentReport integration
 * Requires: com.aventstack:extentreports Maven dependency
 */
public class ExtentReportListener implements ITestListener {
    
    /**
     * On test start - Log to ExtentReport
     * @param result - ITestResult containing test information
     */
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[INFO] ExtentReport: Test started - " + result.getName());
        // ExtentReport implementation would go here
    }
    
    /**
     * On test success - Log to ExtentReport
     * @param result - ITestResult containing test information
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[INFO] ExtentReport: Test passed - " + result.getName());
        // ExtentReport implementation would go here
    }
    
    /**
     * On test failure - Log to ExtentReport
     * @param result - ITestResult containing failure information
     */
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[INFO] ExtentReport: Test failed - " + result.getName());
        // ExtentReport implementation would go here
    }
    
    /**
     * On test skip - Log to ExtentReport
     * @param result - ITestResult containing skip information
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[INFO] ExtentReport: Test skipped - " + result.getName());
        // ExtentReport implementation would go here
    }
}
