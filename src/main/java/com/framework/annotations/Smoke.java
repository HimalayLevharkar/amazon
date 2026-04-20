package com.framework.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Smoke Annotation - Custom annotation for marking smoke tests
 * This annotation marks tests as smoke/critical tests
 * 
 * Usage: @Smoke
 *        public void testCriticalFeature() { }
 */
@Target(ElementType.METHOD)                  // Apply only to methods
@Retention(RetentionPolicy.RUNTIME)          // Available at runtime
public @interface Smoke {
    
    /**
     * Test priority (1-5, lower = higher priority)
     * Default value: 1
     */
    int priority() default 1;
    
    /**
     * Description of the smoke test
     */
    String description() default "";
}
