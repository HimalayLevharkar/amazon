package com.framework.logging;

import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * LoggerUtil Class - Centralized logging utility for the framework
 * Provides static methods for logging at different levels
 * 
 * Design Pattern: Utility class with static methods
 * Uses Java's built-in Logger for simplicity
 */
public class LoggerUtil {
    
    // Static Logger instance for the entire framework
    private static final Logger logger = Logger.getLogger(LoggerUtil.class.getName());
    
    /**
     * Private constructor - Prevents instantiation
     */
    private LoggerUtil() {
        // This constructor is intentionally empty
    }
    
    /**
     * Log information message
     * @param message - Message to log at INFO level
     */
    public static void info(String message) {
        // Log at INFO level
        logger.log(Level.INFO, "[INFO] " + message);
        System.out.println("[INFO] " + message);
    }
    
    /**
     * Log debug message
     * @param message - Message to log at DEBUG level
     */
    public static void debug(String message) {
        // Log at FINE level (equivalent to DEBUG)
        logger.log(Level.FINE, "[DEBUG] " + message);
        System.out.println("[DEBUG] " + message);
    }
    
    /**
     * Log warning message
     * @param message - Message to log at WARNING level
     */
    public static void warn(String message) {
        // Log at WARNING level
        logger.log(Level.WARNING, "[WARNING] " + message);
        System.out.println("[WARNING] " + message);
    }
    
    /**
     * Log error message
     * @param message - Message to log at ERROR level
     */
    public static void error(String message) {
        // Log at SEVERE level (equivalent to ERROR)
        logger.log(Level.SEVERE, "[ERROR] " + message);
        System.err.println("[ERROR] " + message);
    }
    
    /**
     * Log error message with exception
     * @param message - Message to log
     * @param exception - Exception to log
     */
    public static void error(String message, Exception exception) {
        // Log at SEVERE level with exception
        logger.log(Level.SEVERE, "[ERROR] " + message, exception);
        System.err.println("[ERROR] " + message);
        exception.printStackTrace();
    }
}
