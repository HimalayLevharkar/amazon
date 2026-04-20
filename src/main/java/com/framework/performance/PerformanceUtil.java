package com.framework.performance;

/**
 * PerformanceUtil Class - Utility class for performance testing
 * Measures and logs execution time for operations
 * 
 * Design Pattern: Utility class
 * Usage: PerformanceUtil.startTimer(), PerformanceUtil.getElapsedTime()
 */
public class PerformanceUtil {
    
    // ThreadLocal to store start time per thread
    private static ThreadLocal<Long> startTime = new ThreadLocal<>();
    
    /**
     * Private constructor - Prevents instantiation
     */
    private PerformanceUtil() {
        // This constructor is intentionally empty
    }
    
    /**
     * Start performance timer
     * This method records the start time for measuring execution duration
     */
    public static void startTimer() {
        // Record current time in milliseconds
        startTime.set(System.currentTimeMillis());
        
        System.out.println("[PERF] Timer started");
    }
    
    /**
     * Get elapsed time since timer started
     * @return Elapsed time in milliseconds
     */
    public static long getElapsedTime() {
        // Get start time from ThreadLocal
        Long start = startTime.get();
        
        // Check if timer was started
        if (start == null) {
            System.out.println("[WARNING] Timer not started");
            return 0;
        }
        
        // Calculate elapsed time
        long elapsed = System.currentTimeMillis() - start;
        
        // Display elapsed time
        System.out.println("[PERF] Elapsed time: " + elapsed + "ms");
        
        // Return elapsed time
        return elapsed;
    }
    
    /**
     * Stop timer and return elapsed time
     * This method stops the timer and cleans up resources
     * 
     * @return Elapsed time in milliseconds
     */
    public static long stopTimer() {
        // Get elapsed time
        long elapsed = getElapsedTime();
        
        // Remove from ThreadLocal to prevent memory leak
        startTime.remove();
        
        System.out.println("[PERF] Timer stopped. Total time: " + elapsed + "ms");
        
        // Return elapsed time
        return elapsed;
    }
    
    /**
     * Measure execution time of a specific operation
     * @param operationName - Name of the operation
     * @param duration - Duration in milliseconds
     * @return Duration in milliseconds
     */
    public static long measureOperation(String operationName, long duration) {
        // Display operation timing
        System.out.println("[PERF] Operation '" + operationName + "' completed in " + duration + "ms");
        
        // Return the duration
        return duration;
    }
}
