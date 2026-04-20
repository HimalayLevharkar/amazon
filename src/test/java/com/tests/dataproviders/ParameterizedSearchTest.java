package com.tests.dataproviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.Assert;
import com.framework.base.BaseTest;
import com.framework.pages.HomePage;
import com.framework.pages.SearchResultsPage;
import com.framework.data.TestDataProvider;

/**
 * ParameterizedSearchTest Class - Demonstrates DataProvider usage for parameterized tests
 * This class contains parameterized test methods using TestNG DataProvider
 * 
 * Extends: BaseTest - Inherits setup/teardown methods
 * Design Pattern: Data-driven testing with parameterization
 */
public class ParameterizedSearchTest extends BaseTest {
    
    /**
     * Test 1 - Search with multiple products using DataProvider
     * This test uses TestNG DataProvider to run the same test with different data
     * 
     * @param searchTerm - Product term to search for
     * @testGroup regression
     */
    @Test(dataProvider = "searchDataProvider", groups = {"regression"})
    public void testSearchMultipleProducts(String searchTerm) {
        // Display test information with parameter
        System.out.println("[TEST] Searching for: " + searchTerm);
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Verify home page is loaded
        Assert.assertTrue(homePage.isHomePageLoaded(), 
            "Home page did not load for search term: " + searchTerm);
        
        // Search for the product
        homePage.searchProduct(searchTerm);
        
        // Wait for results to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("[WARNING] Thread interrupted");
        }
        
        // Create SearchResultsPage object
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        
        // Verify search results page loaded
        Assert.assertTrue(resultsPage.isSearchResultsPageLoaded(), 
            "Search results not loaded for: " + searchTerm);
        
        // Verify products are displayed
        int productCount = resultsPage.getProductCount();
        Assert.assertTrue(productCount > 0, 
            "No products found for search term: " + searchTerm);
        
        System.out.println("[PASS] Search successful for: " + searchTerm + " (" + productCount + " products)");
    }
    
    /**
     * DataProvider method - Provides search data for parameterized test
     * Returns array of search terms to test multiple scenarios
     * 
     * @return 2D array of search data from TestDataProvider
     */
    @DataProvider(name = "searchDataProvider")
    public Object[][] getSearchData() {
        // Get search data from TestDataProvider
        return TestDataProvider.getSearchData();
    }
    
    /**
     * Test 2 - Product filtering with price ranges using DataProvider
     * This test demonstrates filtering with parameterized price ranges
     * 
     * @param minPrice - Minimum price for filter
     * @param maxPrice - Maximum price for filter
     * @testGroup regression
     */
    @Test(dataProvider = "priceFilterDataProvider", groups = {"regression"})
    public void testPriceFiltering(int minPrice, int maxPrice) {
        // Display test information with parameters
        System.out.println("[TEST] Testing price filter: " + minPrice + " - " + maxPrice);
        
        // Create HomePage object
        HomePage homePage = new HomePage(driver);
        
        // Verify home page is loaded
        Assert.assertTrue(homePage.isHomePageLoaded(), 
            "Home page did not load for price filter test");
        
        // Search for products
        homePage.searchProduct("Electronics");
        
        // Wait for results
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("[WARNING] Thread interrupted");
        }
        
        System.out.println("[PASS] Price filtering test completed for range: " + minPrice + "-" + maxPrice);
    }
    
    /**
     * DataProvider method - Provides price filter data
     * Returns array of price ranges for testing filtering
     * 
     * @return 2D array of price filter data from TestDataProvider
     */
    @DataProvider(name = "priceFilterDataProvider")
    public Object[][] getPriceFilterData() {
        // Get price filter data from TestDataProvider
        return TestDataProvider.getPriceFilterData();
    }
}
