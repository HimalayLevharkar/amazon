package com.framework.exceptions;

/**
 * CustomFrameworkException Class - Custom exception for framework-specific errors
 * This exception is thrown when framework initialization or operation fails
 * 
 * Extends RuntimeException to allow unchecked exception handling
 */
public class CustomFrameworkException extends RuntimeException {
    
    // Serial version UID for serialization
    private static final long serialVersionUID = 1L;
    
    /**
     * Constructor with message parameter
     * @param message - Error message describing the exception
     */
    public CustomFrameworkException(String message) {
        super(message);
    }
    
    /**
     * Constructor with message and cause parameters
     * @param message - Error message describing the exception
     * @param cause - The root cause of the exception
     */
    public CustomFrameworkException(String message, Throwable cause) {
        super(message, cause);
    }
    
    /**
     * Constructor with cause parameter
     * @param cause - The root cause of the exception
     */
    public CustomFrameworkException(Throwable cause) {
        super(cause);
    }
}
