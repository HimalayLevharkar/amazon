package com.framework.constants;

/**
 * AppConstants Class - Contains all application-level constants used across the framework
 * This class holds configuration values, timeouts, URLs, and other constants
 * 
 * Design Pattern: Final class with private constructor (Utility class pattern)
 * All fields are static and final to prevent modification at runtime
 */
public final class AppConstants {
    
    /**
     * Private constructor - Prevents instantiation of this utility class
     * Utility classes should not be instantiated
     */
    private AppConstants() {
        // This constructor is intentionally empty
        // It prevents instantiation of utility class
    }
    
    // ===== Application URLs =====
    /** Base URL for Amazon application */
    public static final String BASE_URL = "https://www.amazon.com";
    
    // ===== Timeout Constants (in seconds) =====
    /** Implicit wait timeout for element presence */
    public static final int IMPLICIT_WAIT = 10;
    
    /** Explicit wait timeout for expected conditions */
    public static final int EXPLICIT_WAIT = 15;
    
    /** Page load timeout */
    public static final int PAGE_LOAD_TIMEOUT = 30;
    
    // ===== File Paths =====
    /** Screenshot directory path */
    public static final String SCREENSHOT_DIR = "reports/screenshots";
    
    /** Log directory path */
    public static final String LOG_DIR = "logs";
    
    /** Test data directory path */
    public static final String TEST_DATA_DIR = "src/test/resources/testdata";
    
    // ===== Report Paths =====
    /** ExtentReport HTML file path */
    public static final String EXTENT_REPORT_PATH = "reports/extent-report/ExtentReport.html";
    
    // ===== Retry Configuration =====
    /** Maximum retry count for failed tests */
    public static final int MAX_RETRY_COUNT = 2;
    
    // ===== Browser Configuration =====
    /** Default browser for test execution */
    public static final String DEFAULT_BROWSER = "chrome";
    
    /** Default environment for test execution */
    public static final String DEFAULT_ENVIRONMENT = "QA";
    
    // ===== Log Level =====
    /** Default log level for framework */
    public static final String LOG_LEVEL = "INFO";
}
