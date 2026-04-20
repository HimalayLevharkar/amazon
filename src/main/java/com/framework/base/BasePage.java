package com.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import com.framework.driver.DriverManager;
import com.framework.utils.WaitUtil;

/**
 * BasePage Class - Base class for all page object classes
 * This class contains common methods and actions applicable to all pages
 * All Page Object classes should extend this class to inherit common functionality
 * 
 * Design Pattern: Page Object Model (POM)
 * Usage: Encapsulate page interactions and reduce code duplication
 */
public class BasePage {
    
    /**
     * Protected WebDriver instance available to all page classes
     * Protected access allows derived page classes to use the driver
     */
    protected WebDriver driver;
    
    /**
     * Constructor - Initializes page with WebDriver instance
     * This constructor is called when a page object is created
     * 
     * @param driver - WebDriver instance from test class
     */
    public BasePage(WebDriver driver) {
        // Store the WebDriver instance for use in page methods
        this.driver = driver;
    }
    
    /**
     * Click on an element
     * This method waits for element to be clickable and then performs click action
     * 
     * @param element - The WebElement to click
     */
    public void clickElement(WebElement element) {
        // Wait for element to be clickable before clicking
        WaitUtil.waitForElementClickable(element, 10);
        
        // Perform click action on the element
        element.click();
        
        System.out.println("[INFO] Clicked on element");
    }
    
    /**
     * Send text to an input element
     * This method clears the element and sends text to it
     * 
     * @param element - The WebElement to type in
     * @param text - The text to be entered
     */
    public void sendText(WebElement element, String text) {
        // Wait for element to be visible
        WaitUtil.waitForElementVisibility(element, 10);
        
        // Clear any existing text in the element
        element.clear();
        
        // Send text to the element
        element.sendKeys(text);
        
        System.out.println("[INFO] Sent text '" + text + "' to element");
    }
    
    /**
     * Get text from an element
     * This method retrieves and returns text content of an element
     * 
     * @param element - The WebElement to get text from
     * @return The text content of the element
     */
    public String getText(WebElement element) {
        // Wait for element to be visible
        WaitUtil.waitForElementVisibility(element, 10);
        
        // Get and return the element's text
        String text = element.getText();
        
        System.out.println("[INFO] Retrieved text from element: " + text);
        
        // Return the text
        return text;
    }
    
    /**
     * Move mouse to an element (Hover)
     * This method simulates mouse hover action on an element
     * 
     * @param element - The WebElement to hover on
     */
    public void hoverElement(WebElement element) {
        // Wait for element to be visible
        WaitUtil.waitForElementVisibility(element, 10);
        
        // Create Actions instance for advanced interactions
        Actions actions = new Actions(driver);
        
        // Perform hover action on the element
        actions.moveToElement(element).perform();
        
        System.out.println("[INFO] Hovered on element");
    }
    
    /**
     * Execute JavaScript code
     * This method executes custom JavaScript in the browser context
     * 
     * @param script - The JavaScript code to execute
     * @return Result of JavaScript execution
     */
    public Object executeJavaScript(String script) {
        // Cast driver to JavascriptExecutor interface
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        
        // Execute JavaScript and return result
        Object result = jsExecutor.executeScript(script);
        
        System.out.println("[INFO] Executed JavaScript");
        
        // Return the result
        return result;
    }
    
    /**
     * Scroll element into view
     * This method scrolls the page to make element visible in viewport
     * 
     * @param element - The WebElement to scroll into view
     */
    public void scrollToElement(WebElement element) {
        // Cast driver to JavascriptExecutor interface
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        
        // Execute JavaScript to scroll element into view
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
        
        System.out.println("[INFO] Scrolled to element");
    }
    
    /**
     * Check if element is displayed
     * This method checks if element is visible on the page
     * 
     * @param element - The WebElement to check
     * @return true if element is displayed, false otherwise
     */
    public boolean isElementDisplayed(WebElement element) {
        try {
            // Check and return if element is displayed
            boolean isDisplayed = element.isDisplayed();
            
            System.out.println("[INFO] Element display status: " + isDisplayed);
            
            // Return the display status
            return isDisplayed;
        } catch (Exception e) {
            // If element not found or error occurs, return false
            System.out.println("[WARNING] Element not displayed or not found");
            return false;
        }
    }
}
