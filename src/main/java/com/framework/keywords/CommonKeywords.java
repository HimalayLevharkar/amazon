package com.framework.keywords;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import com.framework.driver.DriverManager;
import com.framework.utils.WaitUtil;

/**
 * CommonKeywords Class - Reusable keyword methods for common operations
 * This class contains frequently used actions that can be reused across multiple tests
 * 
 * Design Pattern: Keyword-Driven Testing
 * Provides a layer of abstraction for common WebDriver operations
 */
public class CommonKeywords {
    
    /**
     * Private constructor - Prevents instantiation
     */
    private CommonKeywords() {
        // This constructor is intentionally empty
    }
    
    /**
     * Navigate to a URL
     * This keyword navigates to a specified URL
     * 
     * @param url - URL to navigate to
     */
    public static void navigateToUrl(String url) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Navigate to the URL
        driver.navigate().to(url);
        
        System.out.println("[KEYWORD] Navigated to URL: " + url);
    }
    
    /**
     * Click an element by locator
     * This keyword finds and clicks an element
     * 
     * @param by - By locator for the element
     */
    public static void clickElement(By by) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Find element using locator
        WebElement element = driver.findElement(by);
        
        // Wait for element to be clickable
        WaitUtil.waitForElementClickable(element, 10);
        
        // Click the element
        element.click();
        
        System.out.println("[KEYWORD] Clicked element: " + by);
    }
    
    /**
     * Enter text in an input field
     * This keyword finds an input field and enters text
     * 
     * @param by - By locator for the input field
     * @param text - Text to enter
     */
    public static void enterText(By by, String text) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Find element using locator
        WebElement element = driver.findElement(by);
        
        // Wait for element to be visible
        WaitUtil.waitForElementVisibility(element, 10);
        
        // Clear existing text
        element.clear();
        
        // Enter text
        element.sendKeys(text);
        
        System.out.println("[KEYWORD] Entered text '" + text + "' in element: " + by);
    }
    
    /**
     * Get text from an element
     * This keyword retrieves text from a specified element
     * 
     * @param by - By locator for the element
     * @return Text content of the element
     */
    public static String getElementText(By by) {
        // Get WebDriver instance from DriverManager (ThreadLocal)
        WebDriver driver = DriverManager.getDriver();
        
        // Find element using locator
        WebElement element = driver.findElement(by);
        
        // Get element text
        String text = element.getText();
        
        System.out.println("[KEYWORD] Retrieved text from element: " + text);
        
        // Return the text
        return text;
    }
    
    /**
     * Verify element is displayed
     * This keyword checks if an element is visible on page
     * 
     * @param by - By locator for the element
     * @return true if element is displayed, false otherwise
     */
    public static boolean isElementDisplayed(By by) {
        try {
            // Get WebDriver instance from DriverManager (ThreadLocal)
            WebDriver driver = DriverManager.getDriver();
            
            // Find element using locator
            WebElement element = driver.findElement(by);
            
            // Check if element is displayed
            boolean isDisplayed = element.isDisplayed();
            
            System.out.println("[KEYWORD] Element displayed: " + isDisplayed);
            
            // Return the result
            return isDisplayed;
        } catch (Exception e) {
            System.out.println("[KEYWORD] Element not found or not displayed");
            return false;
        }
    }
}
