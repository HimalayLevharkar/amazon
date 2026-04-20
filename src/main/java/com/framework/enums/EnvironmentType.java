package com.framework.enums;

/**
 * EnvironmentType Enum - Represents different test environments
 * This enum defines all environments where tests can be executed
 * 
 * Usage: EnvironmentType.QA, EnvironmentType.STAGING, EnvironmentType.PROD
 */
public enum EnvironmentType {
    // Environment types for testing
    QA("qa"),                           // QA environment
    STAGING("staging"),                 // Staging environment
    PROD("prod");                       // Production environment
    
    // Private variable to hold environment name
    private String envName;
    
    /**
     * Constructor for EnvironmentType enum
     * @param envName - Name of the environment as string
     */
    EnvironmentType(String envName) {
        this.envName = envName;
    }
    
    /**
     * Getter method to retrieve environment name
     * @return envName - The name of the environment
     */
    public String getEnvName() {
        return envName;
    }
}
