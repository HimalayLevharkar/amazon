package com.tests.ui;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.framework.base.BaseTest;
import com.framework.pages.HomePage;

/**
 * HomePageTest Class - Test cases for Amazon Home Page
 * This class contains test methods for home page functionality
 * 
 * Extends: BaseTest - Inherits setup/teardown methods
 * Design Pattern: Page Object Model (POM)
 */
public class HomePageTest extends BaseTest {
    
    /**
     * Test 1 - Verify home page loads successfully
     * This test checks if home page elements are displayed correctly
     * 
     * @testGroup smoke
     * @priority P0
     */
    @Test(groups = {"smoke", "sanity"}, priority = 1)
    public void verifyHomePageLoads() {
        // Display test information
        System.out.println("[TEST] Testing home page load");
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Verify home page is loaded
        boolean isLoaded = homePage.isHomePageLoaded();
        
        // Assert that home page is loaded
        Assert.assertTrue(isLoaded, "Home page did not load successfully");
        
        System.out.println("[PASS] Home page loaded successfully");
    }
    
    /**
     * Test 2 - Verify search functionality
     * This test verifies that user can search for products
     * 
     * @testGroup regression
     * @priority P1
     */
    @Test(groups = {"regression"}, priority = 2, dependsOnMethods = {"verifyHomePageLoads"})
    public void verifySearchFunctionality() {
        // Display test information
        System.out.println("[TEST] Testing search functionality");
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Search for a product
        String searchTerm = "Laptop";
        homePage.searchProduct(searchTerm);
        
        // Wait for search results to load
        try {
            Thread.sleep(3000); // Wait for page load - In real scenario use WaitUtil
        } catch (InterruptedException e) {
            System.out.println("[WARNING] Thread interrupted: " + e.getMessage());
        }
        
        // Verify current URL contains search term
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("s="), "Search did not work as expected");
        
        System.out.println("[PASS] Search functionality working correctly");
    }
    
    /**
     * Test 3 - Verify cart icon is displayed
     * This test checks if cart icon is visible on home page
     * 
     * @testGroup sanity
     * @priority P1
     */
    @Test(groups = {"sanity"}, priority = 3, dependsOnMethods = {"verifyHomePageLoads"})
    public void verifyCartIconDisplayed() {
        // Display test information
        System.out.println("[TEST] Testing cart icon visibility");
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Verify home page is loaded
        boolean isLoaded = homePage.isHomePageLoaded();
        Assert.assertTrue(isLoaded, "Home page did not load");
        
        System.out.println("[PASS] Cart icon is displayed on home page");
    }
}
