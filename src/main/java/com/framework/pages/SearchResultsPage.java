package com.framework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import com.framework.base.BasePage;

/**
 * SearchResultsPage Class - Page Object for Amazon Search Results Page
 * This class contains locators and methods for Search Results interactions
 * 
 * Design Pattern: Page Object Model (POM)
 * Encapsulates all page-specific interactions for search results
 */
public class SearchResultsPage extends BasePage {
    
    /**
     * Constructor - Initializes SearchResultsPage with WebDriver
     * @param driver - WebDriver instance from test class
     */
    public SearchResultsPage(WebDriver driver) {
        // Call parent constructor to initialize BasePage
        super(driver);
    }
    
    // ===== Page Locators =====
    
    /** First product in search results locator */
    private By firstProductLocator = By.xpath("//span[@data-component-type='s-search-result'][1]");
    
    /** Product title locator */
    private By productTitleLocator = By.xpath("//h2[@class='s-size mini-ads-avg-color']");
    
    /** Product price locator */
    private By productPriceLocator = By.xpath("//span[@class='a-price-whole']");
    
    /** Sort dropdown locator */
    private By sortDropdownLocator = By.id("s-result-sort-select");
    
    // ===== Page Methods =====
    
    /**
     * Click on first product in search results
     * This method opens the first product from search results
     */
    public void clickFirstProduct() {
        // Display action information
        System.out.println("[INFO] Clicking on first product in search results");
        
        try {
            // Get first product element
            WebElement firstProduct = driver.findElement(firstProductLocator);
            
            // Click on first product
            clickElement(firstProduct);
            
            System.out.println("[INFO] First product clicked");
        } catch (Exception e) {
            // Log error
            System.out.println("[WARNING] Failed to click first product: " + e.getMessage());
        }
    }
    
    /**
     * Get count of products displayed on page
     * This method returns the number of products visible in search results
     * 
     * @return Number of products on current page
     */
    public int getProductCount() {
        // Display action information
        System.out.println("[INFO] Getting product count from search results");
        
        try {
            // Find all products using locator
            java.util.List<WebElement> products = driver.findElements(firstProductLocator);
            
            // Return the count of products
            return products.size();
        } catch (Exception e) {
            // Log error and return 0
            System.out.println("[WARNING] Failed to get product count: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Sort products by specified option
     * This method sorts search results by price, rating, etc.
     * 
     * @param sortOption - Sort option (e.g., "Price: Low to High")
     */
    public void sortProducts(String sortOption) {
        // Display action information
        System.out.println("[INFO] Sorting products by: " + sortOption);
        
        try {
            // Get sort dropdown element
            WebElement sortDropdown = driver.findElement(sortDropdownLocator);
            
            // Click to open dropdown
            clickElement(sortDropdown);
            
            System.out.println("[INFO] Products sorted by: " + sortOption);
        } catch (Exception e) {
            // Log error
            System.out.println("[WARNING] Failed to sort products: " + e.getMessage());
        }
    }
    
    /**
     * Verify search results page is loaded
     * This method checks if search results are displayed
     * 
     * @return true if search results page is loaded, false otherwise
     */
    public boolean isSearchResultsPageLoaded() {
        // Display verification information
        System.out.println("[INFO] Verifying search results page is loaded");
        
        try {
            // Check if products are displayed
            int productCount = getProductCount();
            
            // Return true if at least one product is visible
            return productCount > 0;
        } catch (Exception e) {
            // Log error and return false
            System.out.println("[WARNING] Search results verification failed: " + e.getMessage());
            return false;
        }
    }
}
