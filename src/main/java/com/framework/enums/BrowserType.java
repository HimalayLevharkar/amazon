package com.framework.enums;

/**
 * BrowserType Enum - Represents supported browser types for testing
 * This enum defines all browsers that can be used in the automation framework
 * 
 * Usage: BrowserType.CHROME, BrowserType.FIREFOX, etc.
 */
public enum BrowserType {
    // Browser types supported by Selenium WebDriver
    CHROME("chrome"),                   // Google Chrome browser
    FIREFOX("firefox"),                 // Mozilla Firefox browser
    EDGE("edge"),                       // Microsoft Edge browser
    SAFARI("safari");                   // Apple Safari browser
    
    // Private variable to hold browser name
    private String browserName;
    
    /**
     * Constructor for BrowserType enum
     * @param browserName - Name of the browser as string
     */
    BrowserType(String browserName) {
        this.browserName = browserName;
    }
    
    /**
     * Getter method to retrieve browser name
     * @return browserName - The name of the browser
     */
    public String getBrowserName() {
        return browserName;
    }
}
