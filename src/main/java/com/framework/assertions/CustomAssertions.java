package com.framework.assertions;

import org.testng.Assert;

/**
 * CustomAssertions Class - Custom assertion wrapper methods
 * Provides assertion methods with enhanced logging and error messages
 * 
 * Design Pattern: Wrapper pattern for assertions
 * Extends TestNG assertions with custom logging
 */
public class CustomAssertions {
    
    /**
     * Private constructor - Prevents instantiation
     */
    private CustomAssertions() {
        // This constructor is intentionally empty
    }
    
    /**
     * Assert that condition is true with custom message
     * @param condition - Boolean condition to assert
     * @param message - Custom error message
     */
    public static void assertTrue(boolean condition, String message) {
        // Display assertion attempt
        System.out.println("[ASSERT] Verifying: " + message);
        
        // Perform assertion
        Assert.assertTrue(condition, message);
        
        // Log success
        System.out.println("[PASS] ✓ Assertion passed: " + message);
    }
    
    /**
     * Assert that condition is false with custom message
     * @param condition - Boolean condition to assert
     * @param message - Custom error message
     */
    public static void assertFalse(boolean condition, String message) {
        // Display assertion attempt
        System.out.println("[ASSERT] Verifying: " + message);
        
        // Perform assertion
        Assert.assertFalse(condition, message);
        
        // Log success
        System.out.println("[PASS] ✓ Assertion passed: " + message);
    }
    
    /**
     * Assert that actual equals expected with custom message
     * @param actual - Actual value
     * @param expected - Expected value
     * @param message - Custom error message
     */
    public static void assertEquals(Object actual, Object expected, String message) {
        // Display assertion attempt
        System.out.println("[ASSERT] Verifying: " + message);
        System.out.println("[ASSERT] Expected: " + expected + ", Actual: " + actual);
        
        // Perform assertion
        Assert.assertEquals(actual, expected, message);
        
        // Log success
        System.out.println("[PASS] ✓ Assertion passed: " + message);
    }
    
    /**
     * Assert that actual does not equal expected with custom message
     * @param actual - Actual value
     * @param expected - Expected value
     * @param message - Custom error message
     */
    public static void assertNotEquals(Object actual, Object expected, String message) {
        // Display assertion attempt
        System.out.println("[ASSERT] Verifying: " + message);
        
        // Perform assertion
        Assert.assertNotEquals(actual, expected, message);
        
        // Log success
        System.out.println("[PASS] ✓ Assertion passed: " + message);
    }
    
    /**
     * Assert that object is not null with custom message
     * @param object - Object to assert for non-null
     * @param message - Custom error message
     */
    public static void assertNotNull(Object object, String message) {
        // Display assertion attempt
        System.out.println("[ASSERT] Verifying: " + message);
        
        // Perform assertion
        Assert.assertNotNull(object, message);
        
        // Log success
        System.out.println("[PASS] ✓ Assertion passed: " + message);
    }
    
    /**
     * Assert that object is null with custom message
     * @param object - Object to assert for null
     * @param message - Custom error message
     */
    public static void assertNull(Object object, String message) {
        // Display assertion attempt
        System.out.println("[ASSERT] Verifying: " + message);
        
        // Perform assertion
        Assert.assertNull(object, message);
        
        // Log success
        System.out.println("[PASS] ✓ Assertion passed: " + message);
    }
}
