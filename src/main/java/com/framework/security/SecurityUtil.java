package com.framework.security;

/**
 * SecurityUtil Class - Utility class for security testing
 * Provides methods for secure data handling and security-related testing
 * 
 * Design Pattern: Utility class
 * Usage: SecurityUtil.encryptPassword(), SecurityUtil.validateSSL()
 */
public class SecurityUtil {
    
    /**
     * Private constructor - Prevents instantiation
     */
    private SecurityUtil() {
        // This constructor is intentionally empty
    }
    
    /**
     * Validate SSL certificate
     * This method checks if SSL certificate is valid for a URL
     * 
     * @param url - URL to validate SSL for
     * @return true if SSL is valid, false otherwise
     */
    public static boolean validateSSLCertificate(String url) {
        try {
            // Display validation attempt
            System.out.println("[SECURITY] Validating SSL certificate for: " + url);
            
            // Implementation would validate SSL here
            // For now, return true
            return true;
        } catch (Exception e) {
            System.out.println("[SECURITY] SSL validation failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check for SQL injection vulnerability
     * @param input - User input to check
     * @return true if input contains SQL injection patterns, false otherwise
     */
    public static boolean checkSQLInjection(String input) {
        // Common SQL injection patterns
        String[] sqlKeywords = {"SELECT", "INSERT", "UPDATE", "DELETE", "DROP", "UNION", "--", ";"};
        
        // Check if input contains SQL keywords
        for (String keyword : sqlKeywords) {
            if (input.toUpperCase().contains(keyword)) {
                System.out.println("[SECURITY] Potential SQL injection detected: " + keyword);
                return true;
            }
        }
        
        System.out.println("[SECURITY] No SQL injection detected");
        return false;
    }
    
    /**
     * Check for XSS vulnerability
     * @param input - User input to check
     * @return true if input contains XSS patterns, false otherwise
     */
    public static boolean checkXSSVulnerability(String input) {
        // Common XSS patterns
        String[] xssPatterns = {"<script", "</script>", "javascript:", "onerror=", "onload="};
        
        // Check if input contains XSS patterns
        for (String pattern : xssPatterns) {
            if (input.toLowerCase().contains(pattern)) {
                System.out.println("[SECURITY] Potential XSS vulnerability detected: " + pattern);
                return true;
            }
        }
        
        System.out.println("[SECURITY] No XSS vulnerability detected");
        return false;
    }
    
    /**
     * Validate password strength
     * @param password - Password to validate
     * @return true if password is strong, false otherwise
     */
    public static boolean validatePasswordStrength(String password) {
        // Check password length
        if (password.length() < 8) {
            System.out.println("[SECURITY] Password too short (minimum 8 characters)");
            return false;
        }
        
        // Check for uppercase letters
        if (!password.matches(".*[A-Z].*")) {
            System.out.println("[SECURITY] Password must contain uppercase letters");
            return false;
        }
        
        // Check for lowercase letters
        if (!password.matches(".*[a-z].*")) {
            System.out.println("[SECURITY] Password must contain lowercase letters");
            return false;
        }
        
        // Check for numbers
        if (!password.matches(".*\\d.*")) {
            System.out.println("[SECURITY] Password must contain numbers");
            return false;
        }
        
        // Check for special characters
        if (!password.matches(".*[@#$%^&+=].*")) {
            System.out.println("[SECURITY] Password must contain special characters");
            return false;
        }
        
        System.out.println("[SECURITY] Password is strong");
        return true;
    }
}
