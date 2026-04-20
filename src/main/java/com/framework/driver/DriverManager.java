package com.framework.driver;

import org.openqa.selenium.WebDriver;
import com.framework.exceptions.CustomFrameworkException;

/**
 * DriverManager Class - Manages WebDriver instances using ThreadLocal pattern
 * This class ensures one WebDriver per thread for parallel test execution
 * 
 * Design Pattern: ThreadLocal Singleton
 * ThreadLocal is essential for parallel test execution to avoid driver conflicts
 */
public class DriverManager {
    
    /**
     * ThreadLocal variable to store WebDriver instance per thread
     * ThreadLocal ensures each thread has its own independent WebDriver instance
     * This prevents driver conflicts when running tests in parallel
     */
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
    
    /**
     * Private constructor - Prevents instantiation of this utility class
     */
    private DriverManager() {
        // This constructor is intentionally empty
        // It prevents instantiation of utility class
    }
    
    /**
     * Set WebDriver instance for the current thread
     * This method stores the WebDriver instance in ThreadLocal for current thread
     * 
     * @param driver - The WebDriver instance to store
     * @throws CustomFrameworkException - If driver is null
     */
    public static void setDriver(WebDriver driver) {
        // Check if driver is null - throw exception if true
        if (driver == null) {
            throw new CustomFrameworkException("WebDriver instance cannot be null");
        }
        
        // Store driver in ThreadLocal for current thread
        tlDriver.set(driver);
        System.out.println("[INFO] WebDriver initialized for thread: " + Thread.currentThread().getId());
    }
    
    /**
     * Get WebDriver instance for the current thread
     * This method retrieves the WebDriver instance from ThreadLocal for current thread
     * 
     * @return WebDriver instance for current thread
     * @throws CustomFrameworkException - If driver is not initialized
     */
    public static WebDriver getDriver() {
        // Get driver from ThreadLocal for current thread
        WebDriver driver = tlDriver.get();
        
        // Check if driver is null - throw exception if true
        if (driver == null) {
            throw new CustomFrameworkException(
                "WebDriver not initialized for thread: " + Thread.currentThread().getId()
            );
        }
        
        // Return the driver instance
        return driver;
    }
    
    /**
     * Remove WebDriver instance for the current thread
     * This method cleans up the WebDriver from ThreadLocal to prevent memory leaks
     * Should be called after test execution completes
     */
    public static void removeDriver() {
        // Get driver from ThreadLocal
        WebDriver driver = tlDriver.get();
        
        // Check if driver exists before closing
        if (driver != null) {
            // Close the browser
            driver.quit();
            System.out.println("[INFO] WebDriver closed for thread: " + Thread.currentThread().getId());
        }
        
        // Remove driver from ThreadLocal
        tlDriver.remove();
        System.out.println("[INFO] WebDriver removed from ThreadLocal");
    }
}
