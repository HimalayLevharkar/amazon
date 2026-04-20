package com.tests.api;

import org.testng.annotations.Test;
import com.framework.api.APIClient;

/**
 * APITest Class - Example test cases for REST API testing
 * This class demonstrates API testing using the APIClient helper class
 * 
 * Note: Actual API testing requires RestAssured or similar library setup
 * This is a placeholder demonstrating the structure
 */
public class APITest {
    
    /**
     * Test 1 - Get user data from API
     * This test makes a GET request to fetch user information
     * 
     * @testGroup api
     */
    @Test(groups = {"api"})
    public void testGetUserData() {
        // Display test information
        System.out.println("[TEST] Testing GET API endpoint");
        
        // Set API base URL
        APIClient.setBaseUrl("https://api.example.com");
        
        // Make GET request
        Object response = APIClient.get("/users/1");
        
        // Assert response
        assert response != null : "Response should not be null";
        
        System.out.println("[PASS] GET API test passed");
    }
    
    /**
     * Test 2 - Create new user via API
     * This test makes a POST request to create a new user
     * 
     * @testGroup api
     */
    @Test(groups = {"api"})
    public void testCreateUser() {
        // Display test information
        System.out.println("[TEST] Testing POST API endpoint");
        
        // Set API base URL
        APIClient.setBaseUrl("https://api.example.com");
        
        // Create request body
        String requestBody = "{ \"name\": \"John Doe\", \"email\": \"john@example.com\" }";
        
        // Make POST request
        Object response = APIClient.post("/users", requestBody);
        
        // Assert response
        assert response != null : "Response should not be null";
        
        System.out.println("[PASS] POST API test passed");
    }
    
    /**
     * Test 3 - Update user data via API
     * This test makes a PUT request to update existing user
     * 
     * @testGroup api
     */
    @Test(groups = {"api"})
    public void testUpdateUser() {
        // Display test information
        System.out.println("[TEST] Testing PUT API endpoint");
        
        // Set API base URL
        APIClient.setBaseUrl("https://api.example.com");
        
        // Create request body
        String requestBody = "{ \"name\": \"Jane Doe\", \"email\": \"jane@example.com\" }";
        
        // Make PUT request
        Object response = APIClient.put("/users/1", requestBody);
        
        // Assert response
        assert response != null : "Response should not be null";
        
        System.out.println("[PASS] PUT API test passed");
    }
    
    /**
     * Test 4 - Delete user via API
     * This test makes a DELETE request to remove a user
     * 
     * @testGroup api
     */
    @Test(groups = {"api"})
    public void testDeleteUser() {
        // Display test information
        System.out.println("[TEST] Testing DELETE API endpoint");
        
        // Set API base URL
        APIClient.setBaseUrl("https://api.example.com");
        
        // Make DELETE request
        Object response = APIClient.delete("/users/1");
        
        // Assert response
        assert response != null : "Response should not be null";
        
        System.out.println("[PASS] DELETE API test passed");
    }
}
