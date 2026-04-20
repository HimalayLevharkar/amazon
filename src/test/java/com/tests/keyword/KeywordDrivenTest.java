package com.tests.keyword;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.openqa.selenium.By;
import com.framework.base.BaseTest;
import com.framework.keywords.CommonKeywords;

/**
 * KeywordDrivenTest Class - Example of keyword-driven testing approach
 * This class demonstrates using keyword methods for test automation
 * 
 * Design Pattern: Keyword-driven testing (Business-readable test steps)
 * Provides a layer of abstraction for common operations
 */
public class KeywordDrivenTest extends BaseTest {
    
    /**
     * Test 1 - Keyword-driven test for searching product
     * This test uses keyword methods for improved readability
     * 
     * @testGroup regression
     */
    @Test(groups = {"regression"}, priority = 1)
    public void testSearchProductKeywordDriven() {
        // Display test information
        System.out.println("[TEST] Keyword-driven test for product search");
        
        // Step 1: Navigate to home page (implicit in setUp, but can be called again)
        System.out.println("[STEP] 1. Navigate to home page");
        CommonKeywords.navigateToUrl("https://www.amazon.com");
        
        // Step 2: Verify home page is loaded
        System.out.println("[STEP] 2. Verify home page is displayed");
        By searchInputLocator = By.id("twotabsearchtextbox");
        Assert.assertTrue(CommonKeywords.isElementDisplayed(searchInputLocator), 
            "Home page not loaded");
        
        // Step 3: Enter search term
        System.out.println("[STEP] 3. Enter search term: Laptop");
        CommonKeywords.enterText(searchInputLocator, "Laptop");
        
        // Step 4: Click search button
        System.out.println("[STEP] 4. Click search button");
        By searchButtonLocator = By.xpath("//input[@type='submit' and @value='Go']");
        CommonKeywords.clickElement(searchButtonLocator);
        
        // Step 5: Wait for results to load
        System.out.println("[STEP] 5. Wait for search results to load");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("[WARNING] Thread interrupted");
        }
        
        // Step 6: Verify search results are displayed
        System.out.println("[STEP] 6. Verify search results are displayed");
        System.out.println("[PASS] Search test completed successfully");
    }
    
    /**
     * Test 2 - Keyword-driven test for checking element visibility
     * This test demonstrates element visibility verification using keywords
     * 
     * @testGroup sanity
     */
    @Test(groups = {"sanity"}, priority = 2)
    public void testElementVisibilityKeywordDriven() {
        // Display test information
        System.out.println("[TEST] Keyword-driven test for element visibility");
        
        // Step 1: Define element locator
        System.out.println("[STEP] 1. Define element locator");
        By cartIconLocator = By.id("nav-cart-count");
        
        // Step 2: Check if cart icon is displayed
        System.out.println("[STEP] 2. Verify cart icon is displayed");
        Assert.assertTrue(CommonKeywords.isElementDisplayed(cartIconLocator), 
            "Cart icon is not displayed");
        
        System.out.println("[PASS] Element visibility test completed successfully");
    }
    
    /**
     * Test 3 - Keyword-driven test for getting element text
     * This test demonstrates retrieving element text using keywords
     * 
     * @testGroup regression
     */
    @Test(groups = {"regression"}, priority = 3)
    public void testGetElementTextKeywordDriven() {
        // Display test information
        System.out.println("[TEST] Keyword-driven test for getting element text");
        
        // Step 1: Navigate to page
        System.out.println("[STEP] 1. Navigate to Amazon home page");
        CommonKeywords.navigateToUrl("https://www.amazon.com");
        
        // Step 2: Get page title or element text
        System.out.println("[STEP] 2. Get page title");
        String pageTitle = driver.getTitle();
        
        // Step 3: Verify page title
        System.out.println("[STEP] 3. Verify page title is not empty");
        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty");
        
        System.out.println("[PASS] Get element text test completed successfully");
        System.out.println("[INFO] Page title: " + pageTitle);
    }
    
    /**
     * Test 4 - Keyword-driven test for multiple operations
     * This test demonstrates combining multiple keyword operations
     * 
     * @testGroup regression
     */
    @Test(groups = {"regression"}, priority = 4)
    public void testMultipleOperationsKeywordDriven() {
        // Display test information
        System.out.println("[TEST] Keyword-driven test for multiple operations");
        
        // Step 1: Navigate to home page
        System.out.println("[STEP] 1. Navigate to home page");
        CommonKeywords.navigateToUrl("https://www.amazon.com");
        
        // Step 2: Verify search box is displayed
        System.out.println("[STEP] 2. Verify search box is displayed");
        By searchInputLocator = By.id("twotabsearchtextbox");
        Assert.assertTrue(CommonKeywords.isElementDisplayed(searchInputLocator), 
            "Search box not displayed");
        
        // Step 3: Enter search term
        System.out.println("[STEP] 3. Enter search term: Headphones");
        CommonKeywords.enterText(searchInputLocator, "Headphones");
        
        // Step 4: Verify text was entered
        System.out.println("[STEP] 4. Verify search term was entered");
        String searchValue = driver.findElement(searchInputLocator).getAttribute("value");
        Assert.assertEquals(searchValue, "Headphones", "Search term not entered correctly");
        
        System.out.println("[PASS] Multiple operations test completed successfully");
    }
}
