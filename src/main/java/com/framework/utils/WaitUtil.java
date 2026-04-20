package com.framework.utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.framework.constants.AppConstants;
import com.framework.driver.DriverManager;

/**
 * WaitUtil Class - Utility class for handling explicit and implicit waits
 * This class provides helper methods for various wait conditions in Selenium
 * 
 * Design Pattern: Utility class
 * Rule: Never use Thread.sleep() - Always use WebDriverWait with explicit waits
 */
public class WaitUtil {
    
    /**
     * Private constructor - Prevents instantiation of this utility class
     */
    private WaitUtil() {
        // This constructor is intentionally empty
        // It prevents instantiation of utility class
    }
    
    /**
     * Wait for element to be present in the DOM
     * This method waits until element is present in DOM regardless of visibility
     * 
     * @param element - The WebElement to wait for
     * @param timeoutInSeconds - Timeout in seconds
     * @return WebElement if found within timeout
     */
    public static WebElement waitForElementPresence(WebElement element, int timeoutInSeconds) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Create WebDriverWait instance with specified timeout
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeoutInSeconds));
        
        System.out.println("[INFO] Waiting for element presence with timeout: " + timeoutInSeconds + " seconds");
        
        // Wait for element to be present and return it
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(null)).get(0);
    }
    
    /**
     * Wait for element to be visible on the page
     * This method waits until element is visible and interactable
     * 
     * @param element - The WebElement to wait for visibility
     * @param timeoutInSeconds - Timeout in seconds
     * @return WebElement if visible within timeout
     */
    public static WebElement waitForElementVisibility(WebElement element, int timeoutInSeconds) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Create WebDriverWait instance with specified timeout
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeoutInSeconds));
        
        System.out.println("[INFO] Waiting for element visibility with timeout: " + timeoutInSeconds + " seconds");
        
        // Wait for element to be visible and return it
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    /**
     * Wait for element to be clickable
     * This method waits until element is both visible and enabled
     * 
     * @param element - The WebElement to wait for clickability
     * @param timeoutInSeconds - Timeout in seconds
     * @return WebElement if clickable within timeout
     */
    public static WebElement waitForElementClickable(WebElement element, int timeoutInSeconds) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Create WebDriverWait instance with specified timeout
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeoutInSeconds));
        
        System.out.println("[INFO] Waiting for element to be clickable with timeout: " + timeoutInSeconds + " seconds");
        
        // Wait for element to be clickable and return it
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    /**
     * Set implicit wait for WebDriver
     * Implicit wait is applied to all element finding methods
     * 
     * @param timeoutInSeconds - Timeout in seconds
     */
    public static void setImplicitWait(int timeoutInSeconds) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Set implicit wait using Duration.ofSeconds - Selenium 4 API
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeoutInSeconds));
        
        System.out.println("[INFO] Implicit wait set to: " + timeoutInSeconds + " seconds");
    }
    
    /**
     * Wait for page to load completely
     * This method uses JavaScript to check if document is ready state is complete
     * 
     * @param timeoutInSeconds - Timeout in seconds
     */
    public static void waitForPageLoad(int timeoutInSeconds) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Create WebDriverWait instance with specified timeout
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeoutInSeconds));
        
        System.out.println("[INFO] Waiting for page to load with timeout: " + timeoutInSeconds + " seconds");
        
        // Wait for document ready state to be 'complete'
        wait.until(webDriver -> {
            // Execute JavaScript to check document ready state
            String readyState = (String) ((org.openqa.selenium.JavascriptExecutor) webDriver)
                .executeScript("return document.readyState");
            
            // Return true if ready state is 'complete'
            return readyState.equals("complete");
        });
    }
}
