package com.framework.data;

/**
 * TestDataProvider Class - Provides test data for parameterized tests
 * This class supplies data to test cases using TestNG DataProvider
 * 
 * Design Pattern: Data Provider pattern for parameterized testing
 * Usage: @DataProvider and @Test(dataProvider = "searchDataProvider")
 */
public class TestDataProvider {
    
    /**
     * Private constructor - Prevents instantiation
     */
    private TestDataProvider() {
        // This constructor is intentionally empty
    }
    
    /**
     * Provide search data for search tests
     * Returns array of search terms to test multiple scenarios
     * 
     * @return 2D array of search data
     */
    public static Object[][] getSearchData() {
        // Create 2D array with search test data
        return new Object[][] {
            {"Laptop"},           // Search term 1
            {"Headphones"},       // Search term 2
            {"Phone"},            // Search term 3
            {"Monitor"},          // Search term 4
            {"Keyboard"}          // Search term 5
        };
    }
    
    /**
     * Provide product data for product tests
     * Returns array of product information for testing
     * 
     * @return 2D array of product data
     */
    public static Object[][] getProductData() {
        // Create 2D array with product test data [productName, category, minPrice]
        return new Object[][] {
            {"Dell Laptop", "Electronics", 50000},
            {"Sony Headphones", "Electronics", 5000},
            {"iPhone 13", "Mobile", 70000},
            {"Samsung Monitor", "Electronics", 20000}
        };
    }
    
    /**
     * Provide user login data for authentication tests
     * Returns array of user credentials for testing
     * 
     * @return 2D array of user login data
     */
    public static Object[][] getLoginData() {
        // Create 2D array with login credentials [email, password, expectedResult]
        return new Object[][] {
            {"valid@example.com", "ValidPass@123", true},
            {"invalid@example.com", "WrongPassword", false},
            {"", "Password@123", false},
            {"email@example.com", "", false}
        };
    }
    
    /**
     * Provide price filter data for filtering tests
     * Returns array of price ranges for testing filters
     * 
     * @return 2D array of price filter data
     */
    public static Object[][] getPriceFilterData() {
        // Create 2D array with price ranges [minPrice, maxPrice]
        return new Object[][] {
            {100, 1000},
            {1000, 5000},
            {5000, 10000},
            {10000, 50000}
        };
    }
}
