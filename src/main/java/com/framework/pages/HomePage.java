package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import com.framework.base.BasePage;

/**
 * HomePage Class - Page Object for Amazon Home Page
 * This class contains locators and methods for Home Page interactions
 * 
 * Design Pattern: Page Object Model (POM)
 * Encapsulates all page-specific interactions
 */
public class HomePage extends BasePage {
    
    /**
     * Constructor - Initializes HomePage with WebDriver
     * @param driver - WebDriver instance from test class
     */
    public HomePage(WebDriver driver) {
        // Call parent constructor to initialize BasePage
        super(driver);
    }
    
    // ===== Page Locators =====
    // Using By objects for better maintainability
    
    /** Search input field locator */
    private By searchInputLocator = By.id("twotabsearchtextbox");
    
    /** Search button locator */
    private By searchButtonLocator = By.xpath("//input[@type='submit' and @value='Go']");
    
    /** Cart icon locator */
    private By cartIconLocator = By.id("nav-cart-count");
    
    /** Deals link locator */
    private By dealsLinkLocator = By.linkText("Deals");
    
    // ===== Page Methods =====
    
    /**
     * Search for a product by keyword
     * This method enters search term and performs search action
     * 
     * @param searchTerm - Product name/keyword to search
     */
    public void searchProduct(String searchTerm) {
        // Display action information
        System.out.println("[INFO] Searching for product: " + searchTerm);
        
        // Get search input element
        WebElement searchInput = driver.findElement(searchInputLocator);
        
        // Send search term to search input
        sendText(searchInput, searchTerm);
        
        // Get search button element
        WebElement searchButton = driver.findElement(searchButtonLocator);
        
        // Click search button
        clickElement(searchButton);
        
        System.out.println("[INFO] Search initiated for: " + searchTerm);
    }
    
    /**
     * Click on cart icon to view shopping cart
     * This method navigates user to shopping cart page
     */
    public void clickCart() {
        // Display action information
        System.out.println("[INFO] Clicking on cart icon");
        
        // Get cart icon element
        WebElement cartIcon = driver.findElement(cartIconLocator);
        
        // Click cart icon
        clickElement(cartIcon);
        
        System.out.println("[INFO] Cart icon clicked");
    }
    
    /**
     * Click on deals link
     * This method navigates user to deals page
     */
    public void clickDeals() {
        // Display action information
        System.out.println("[INFO] Clicking on deals link");
        
        // Get deals link element
        WebElement dealsLink = driver.findElement(dealsLinkLocator);
        
        // Click deals link
        clickElement(dealsLink);
        
        System.out.println("[INFO] Deals link clicked");
    }
    
    /**
     * Verify home page is loaded
     * This method checks if home page elements are displayed
     * 
     * @return true if home page is loaded, false otherwise
     */
    public boolean isHomePageLoaded() {
        // Display verification information
        System.out.println("[INFO] Verifying home page is loaded");
        
        try {
            // Check if search input is displayed
            WebElement searchInput = driver.findElement(searchInputLocator);
            
            // Return true if search input is visible
            return isElementDisplayed(searchInput);
        } catch (Exception e) {
            // Log error and return false
            System.out.println("[WARNING] Home page verification failed: " + e.getMessage());
            return false;
        }
    }
}
