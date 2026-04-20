package com.framework.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import com.framework.utils.ScreenshotUtil;

/**
 * TestListener Class - Implements TestNG ITestListener for test execution events
 * This listener captures screenshots on test failure and logs test execution details
 * 
 * Design Pattern: Observer Pattern (via TestNG Listener)
 * This class hooks into TestNG lifecycle to handle test events
 */
public class TestListener implements ITestListener {
    
    /**
     * On test start - Called when test method starts
     * @param result - ITestResult containing test information
     */
    @Override
    public void onTestStart(ITestResult result) {
        // Display test start information
        System.out.println("[INFO] ============================================");
        System.out.println("[INFO] Test Started: " + result.getName());
        System.out.println("[INFO] Class: " + result.getTestClass().getName());
        System.out.println("[INFO] ============================================");
    }
    
    /**
     * On test success - Called when test passes
     * @param result - ITestResult containing test information
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        // Display test pass information
        System.out.println("[PASS] ✓ Test Passed: " + result.getName());
        System.out.println("[INFO] Duration: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
    }
    
    /**
     * On test failure - Called when test fails
     * @param result - ITestResult containing failure information
     */
    @Override
    public void onTestFailure(ITestResult result) {
        // Display test failure information
        System.out.println("[FAIL] ✗ Test Failed: " + result.getName());
        
        // Print exception/error message
        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            System.out.println("[ERROR] " + throwable.getMessage());
            throwable.printStackTrace();
        }
        
        // Take screenshot on failure
        try {
            String screenshotPath = ScreenshotUtil.takeScreenshot(result.getName());
            System.out.println("[INFO] Screenshot captured at: " + screenshotPath);
        } catch (Exception e) {
            System.out.println("[WARNING] Failed to take screenshot: " + e.getMessage());
        }
        
        // Duration information
        System.out.println("[INFO] Duration: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
    }
    
    /**
     * On test skip - Called when test is skipped
     * @param result - ITestResult containing skip information
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        // Display test skip information
        System.out.println("[SKIP] ⊘ Test Skipped: " + result.getName());
        
        // Print skip reason if available
        Throwable throwable = result.getThrowable();
        if (throwable != null) {
            System.out.println("[INFO] Reason: " + throwable.getMessage());
        }
    }
    
    /**
     * On test failure but within success percentage
     * @param result - ITestResult containing test information
     */
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Display test warning information
        System.out.println("[WARNING] Test failed but within success percentage: " + result.getName());
    }
}
