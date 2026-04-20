package com.tests.ui;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.framework.base.BaseTest;
import com.framework.pages.HomePage;
import com.framework.pages.SearchResultsPage;

/**
 * SearchTest Class - Test cases for Amazon Search Functionality
 * This class contains test methods for search-related functionality
 * 
 * Extends: BaseTest - Inherits setup/teardown methods
 * Design Pattern: Page Object Model (POM)
 */
public class SearchTest extends BaseTest {
    
    /**
     * Test 1 - Search for a product and verify results
     * This test searches for a product and validates search results page
     * 
     * @testGroup smoke
     * @priority P0
     */
    @Test(groups = {"smoke", "regression"}, priority = 1)
    public void searchProductAndVerifyResults() {
        // Display test information
        System.out.println("[TEST] Testing product search functionality");
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Verify home page is loaded
        Assert.assertTrue(homePage.isHomePageLoaded(), "Home page did not load");
        System.out.println("[INFO] Home page loaded successfully");
        
        // Search for a product
        String searchTerm = "Headphones";
        homePage.searchProduct(searchTerm);
        
        // Wait for search results to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("[WARNING] Thread interrupted");
        }
        
        // Create SearchResultsPage object
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        
        // Verify search results page is loaded
        Assert.assertTrue(resultsPage.isSearchResultsPageLoaded(), 
            "Search results page did not load");
        System.out.println("[INFO] Search results page loaded successfully");
        
        // Get product count
        int productCount = resultsPage.getProductCount();
        Assert.assertTrue(productCount > 0, "No products found in search results");
        System.out.println("[INFO] Found " + productCount + " products");
        
        System.out.println("[PASS] Product search completed successfully");
    }
    
    /**
     * Test 2 - Search multiple products
     * This test performs multiple searches to verify search consistency
     * 
     * @testGroup regression
     * @priority P1
     */
    @Test(groups = {"regression"}, priority = 2)
    public void searchMultipleProducts() {
        // Display test information
        System.out.println("[TEST] Testing multiple product searches");
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Array of search terms to test
        String[] searchTerms = {"Phone", "Tablet", "Keyboard"};
        
        // Loop through each search term
        for (String searchTerm : searchTerms) {
            System.out.println("[INFO] Searching for: " + searchTerm);
            
            // Navigate to home page
            driver.navigate().to("https://www.amazon.com");
            
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("[WARNING] Thread interrupted");
            }
            
            // Perform search
            homePage.searchProduct(searchTerm);
            
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("[WARNING] Thread interrupted");
            }
            
            // Create SearchResultsPage object
            SearchResultsPage resultsPage = new SearchResultsPage(driver);
            
            // Verify results page loaded
            Assert.assertTrue(resultsPage.isSearchResultsPageLoaded(), 
                "Search results not loaded for: " + searchTerm);
            
            System.out.println("[INFO] Search successful for: " + searchTerm);
        }
        
        System.out.println("[PASS] All product searches completed successfully");
    }
    
    /**
     * Test 3 - Verify search result products count
     * This test validates that search results display products
     * 
     * @testGroup sanity
     * @priority P1
     */
    @Test(groups = {"sanity"}, priority = 3)
    public void verifySearchResultsCount() {
        // Display test information
        System.out.println("[TEST] Testing search results count");
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Search for a product
        homePage.searchProduct("Monitor");
        
        // Wait for results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("[WARNING] Thread interrupted");
        }
        
        // Create SearchResultsPage object
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        
        // Get product count
        int productCount = resultsPage.getProductCount();
        
        // Verify at least one product is displayed
        Assert.assertTrue(productCount >= 1, "Expected at least 1 product in results");
        
        System.out.println("[PASS] Search results count verification passed");
    }
}
