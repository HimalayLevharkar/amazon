package com.framework.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import com.framework.constants.AppConstants;
import com.framework.exceptions.CustomFrameworkException;

/**
 * ConfigReader Class - Reads and manages configuration properties from .properties files
 * This class loads environment-specific configurations and provides getters for config values
 * 
 * Design Pattern: Singleton pattern (Static initialization block)
 * Usage: ConfigReader.getProperty("key")
 */
public class ConfigReader {
    
    // Static Properties object to hold all configuration values
    private static Properties properties = new Properties();
    
    /**
     * Static initialization block - Loads global properties when class is loaded
     * This block executes only once when the class is first loaded into memory
     */
    static {
        // Load global.properties file which contains common configuration
        loadProperties("config/global.properties");
        System.out.println("[INFO] Global configuration loaded successfully");
    }
    
    /**
     * Load properties from a specific .properties file
     * This method reads the file and stores properties in the static Properties object
     * 
     * @param filePath - Path to the properties file
     * @throws CustomFrameworkException - If file is not found or cannot be read
     */
    public static void loadProperties(String filePath) {
        try {
            // Create FileInputStream to read the properties file
            FileInputStream fis = new FileInputStream(filePath);
            
            // Load properties from the input stream
            properties.load(fis);
            
            // Close the input stream to free resources
            fis.close();
            
            System.out.println("[INFO] Properties loaded from: " + filePath);
        } catch (IOException e) {
            // Throw custom exception if file cannot be read
            throw new CustomFrameworkException("Failed to load properties from: " + filePath, e);
        }
    }
    
    /**
     * Get property value by key
     * This method retrieves a configuration value using the specified key
     * 
     * @param key - The property key to retrieve
     * @return The property value as String, or empty string if key not found
     */
    public static String getProperty(String key) {
        // Return property value, or empty string if key doesn't exist
        return properties.getProperty(key, "");
    }
    
    /**
     * Get property value by key with default value
     * This method retrieves a configuration value with fallback to default if key not found
     * 
     * @param key - The property key to retrieve
     * @param defaultValue - Default value if key is not found
     * @return The property value or defaultValue if key not found
     */
    public static String getProperty(String key, String defaultValue) {
        // Return property value, or defaultValue if key doesn't exist
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * Get property as Integer
     * This method retrieves a configuration value and converts it to Integer
     * 
     * @param key - The property key to retrieve
     * @return The property value as Integer
     */
    public static Integer getIntProperty(String key) {
        // Get property value and convert to Integer
        String value = getProperty(key);
        
        // Return converted integer value
        return Integer.parseInt(value);
    }
    
    /**
     * Get property as Boolean
     * This method retrieves a configuration value and converts it to Boolean
     * 
     * @param key - The property key to retrieve
     * @return The property value as Boolean
     */
    public static Boolean getBooleanProperty(String key) {
        // Get property value and convert to Boolean
        String value = getProperty(key);
        
        // Return true if value is "true" (case-insensitive), false otherwise
        return Boolean.parseBoolean(value);
    }
}
