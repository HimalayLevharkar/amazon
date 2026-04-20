package com.framework.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Retry Annotation - Custom annotation for retrying failed tests
 * This annotation can be applied to test methods to automatically retry on failure
 * 
 * Usage: @Retry(count = 2)
 *        public void testMethod() { }
 */
@Target(ElementType.METHOD)                  // Apply only to methods
@Retention(RetentionPolicy.RUNTIME)          // Available at runtime
public @interface Retry {
    
    /**
     * Number of times to retry failed test
     * Default value: 1
     */
    int count() default 1;
    
    /**
     * Reason/description for retry
     * Default value: "Retrying failed test"
     */
    String reason() default "Retrying failed test";
}
