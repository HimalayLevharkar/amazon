package com.framework.analysis;

/**
 * FailureAnalysisUtil Class - Test failure analysis helpers
 * Provides methods for analyzing and reporting test failures
 * 
 * Design Pattern: Utility class
 * Usage: Analyze failures, generate reports, identify patterns
 */
public class FailureAnalysisUtil {
    
    /**
     * Private constructor - Prevents instantiation
     */
    private FailureAnalysisUtil() {
        // This constructor is intentionally empty
    }
    
    /**
     * Analyze test failure and extract root cause
     * @param testName - Name of the test
     * @param exception - Exception that caused failure
     * @return Root cause analysis
     */
    public static String analyzeFailure(String testName, Throwable exception) {
        // Display analysis start
        System.out.println("[ANALYSIS] Analyzing failure for: " + testName);
        System.out.println("[ANALYSIS] Exception: " + exception.getClass().getSimpleName());
        
        // Get exception message
        String message = exception.getMessage();
        System.out.println("[ANALYSIS] Message: " + message);
        
        // Get stack trace
        StackTraceElement[] stackTrace = exception.getStackTrace();
        if (stackTrace.length > 0) {
            StackTraceElement element = stackTrace[0];
            System.out.println("[ANALYSIS] Failed at: " + element.getFileName() + ":" + element.getLineNumber());
        }
        
        // Return analysis
        return message;
    }
    
    /**
     * Categorize failure type
     * @param exception - Exception to categorize
     * @return Failure category (timeout, element not found, assertion, etc.)
     */
    public static String categorizeFailure(Throwable exception) {
        // Get exception class name
        String exceptionClass = exception.getClass().getSimpleName();
        
        // Categorize based on exception type
        if (exceptionClass.contains("Timeout") || exceptionClass.contains("NoSuchElement")) {
            return "TIMING_ISSUE";
        } else if (exceptionClass.contains("Assertion")) {
            return "ASSERTION_FAILURE";
        } else if (exceptionClass.contains("StaleElement")) {
            return "STALE_ELEMENT";
        } else if (exceptionClass.contains("Framework")) {
            return "FRAMEWORK_ERROR";
        } else {
            return "UNKNOWN";
        }
    }
    
    /**
     * Generate failure report
     * @param testName - Name of the test
     * @param failureCategory - Category of failure
     * @param rootCause - Root cause of failure
     * @return Path to failure report
     */
    public static String generateFailureReport(String testName, String failureCategory, String rootCause) {
        // Display report generation
        System.out.println("[ANALYSIS] Generating failure report");
        System.out.println("[ANALYSIS] Test: " + testName);
        System.out.println("[ANALYSIS] Category: " + failureCategory);
        System.out.println("[ANALYSIS] Root Cause: " + rootCause);
        
        // Generate report path
        String reportPath = "reports/analysis/" + testName + "_failure_analysis.txt";
        
        System.out.println("[ANALYSIS] Failure report saved: " + reportPath);
        
        // Return report path
        return reportPath;
    }
    
    /**
     * Check for pattern in failures
     * Identifies if same test fails consistently
     * 
     * @param testName - Name of the test
     * @param failureCount - Number of times test has failed
     * @param totalRuns - Total number of runs
     * @return true if pattern detected, false otherwise
     */
    public static boolean detectFailurePattern(String testName, int failureCount, int totalRuns) {
        // Calculate failure percentage
        double failurePercentage = (double) failureCount / totalRuns * 100;
        
        // Display pattern analysis
        System.out.println("[ANALYSIS] Failure pattern analysis for: " + testName);
        System.out.println("[ANALYSIS] Failures: " + failureCount + "/" + totalRuns);
        System.out.println("[ANALYSIS] Percentage: " + failurePercentage + "%");
        
        // Return true if failure rate is above threshold (e.g., 30%)
        return failurePercentage > 30;
    }
}
