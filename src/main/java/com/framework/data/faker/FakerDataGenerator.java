package com.framework.data.faker;

/**
 * FakerDataGenerator Class - JavaFaker based test data generation
 * Generates random, realistic test data (names, emails, addresses, etc.)
 * 
 * Design Pattern: Utility class
 * Requires: JavaFaker library
 */
public class FakerDataGenerator {
    
    /**
     * Private constructor - Prevents instantiation
     */
    private FakerDataGenerator() {
        // This constructor is intentionally empty
    }
    
    /**
     * Generate random first name
     * @return Random first name
     */
    public static String generateFirstName() {
        // Display information
        System.out.println("[FAKER] Generating random first name");
        
        // Implementation would use JavaFaker to generate name
        // For now, return placeholder
        return "John";
    }
    
    /**
     * Generate random last name
     * @return Random last name
     */
    public static String generateLastName() {
        // Display information
        System.out.println("[FAKER] Generating random last name");
        
        // Implementation would use JavaFaker to generate last name
        // For now, return placeholder
        return "Doe";
    }
    
    /**
     * Generate random email
     * @return Random email address
     */
    public static String generateEmail() {
        // Display information
        System.out.println("[FAKER] Generating random email");
        
        // Implementation would use JavaFaker to generate email
        // For now, return placeholder
        return "test" + System.nanoTime() + "@example.com";
    }
    
    /**
     * Generate random phone number
     * @return Random phone number
     */
    public static String generatePhoneNumber() {
        // Display information
        System.out.println("[FAKER] Generating random phone number");
        
        // Implementation would use JavaFaker to generate phone number
        // For now, return placeholder
        return "+1-" + ((int)(Math.random() * 900)) + 100 + "-" + ((int)(Math.random() * 8000)) + 1000;
    }
    
    /**
     * Generate random address
     * @return Random address
     */
    public static String generateAddress() {
        // Display information
        System.out.println("[FAKER] Generating random address");
        
        // Implementation would use JavaFaker to generate address
        // For now, return placeholder
        return "123 Test Street, Test City, TC 12345";
    }
    
    /**
     * Generate random username
     * @return Random username
     */
    public static String generateUsername() {
        // Display information
        System.out.println("[FAKER] Generating random username");
        
        // Implementation would use JavaFaker to generate username
        // For now, return placeholder
        return "user_" + System.nanoTime();
    }
    
    /**
     * Generate random password
     * @return Random password (strong password)
     */
    public static String generatePassword() {
        // Display information
        System.out.println("[FAKER] Generating random password");
        
        // Generate strong password format: Uppercase + lowercase + numbers + special chars
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        StringBuilder password = new StringBuilder();
        
        // Generate 12 character password
        for (int i = 0; i < 12; i++) {
            password.append(chars.charAt((int)(Math.random() * chars.length())));
        }
        
        // Return generated password
        return password.toString();
    }
}
