package com.framework.runner;

import org.testng.TestNG;
import java.util.ArrayList;
import java.util.List;

/**
 * TestRunner Class - Main entry point for running tests programmatically
 * This class provides a way to trigger test execution from code
 * 
 * Usage: java -cp . com.framework.runner.TestRunner
 * Or right-click on this class in Eclipse and Run As Java Application
 */
public class TestRunner {
    
    /**
     * Main method - Entry point for test execution
     * This method can be used to trigger tests programmatically
     * 
     * @param args - Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Display application header
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║  Amazon Automation Testing Framework                ║");
        System.out.println("║  Test Execution Started                             ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println();
        
        // Create TestNG instance
        TestNG testng = new TestNG();
        
        // Create list to hold test suite files
        List<String> suites = new ArrayList<>();
        
        // Add smoke test suite to execution list
        suites.add("testng-suites/smoke.xml");
        
        // Set the suite files to TestNG
        testng.setTestSuites(suites);
        
        // Set verbosity level (0-10, higher = more verbose)
        testng.setVerbose(2);
        
        // Display execution configuration
        System.out.println("[INFO] Running Test Suite: testng-suites/smoke.xml");
        System.out.println("[INFO] Verbosity Level: 2");
        System.out.println();
        
        // Run the test suites
        testng.run();
        
        // Display completion status
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║  Test Execution Completed                          ║");
        System.out.println("║  Check test-output directory for detailed results  ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }
    
    /**
     * Alternative method to run specific test suite
     * This method allows passing suite name as parameter
     * 
     * @param suiteName - Name of the test suite file to run
     */
    public static void runTestSuite(String suiteName) {
        // Display execution information
        System.out.println("[INFO] Running Test Suite: " + suiteName);
        
        // Create TestNG instance
        TestNG testng = new TestNG();
        
        // Create list to hold test suite files
        List<String> suites = new ArrayList<>();
        
        // Add specified suite file
        suites.add(suiteName);
        
        // Set the suite files to TestNG
        testng.setTestSuites(suites);
        
        // Run the test suites
        testng.run();
        
        // Display completion information
        System.out.println("[INFO] Test Suite Execution Completed: " + suiteName);
    }
    
    /**
     * Run all available test suites
     * This method runs smoke, regression, and sanity test suites
     */
    public static void runAllTestSuites() {
        // Display execution information
        System.out.println("[INFO] Running All Test Suites");
        
        // Create TestNG instance
        TestNG testng = new TestNG();
        
        // Create list to hold test suite files
        List<String> suites = new ArrayList<>();
        
        // Add all test suites
        suites.add("testng-suites/smoke.xml");
        suites.add("testng-suites/regression.xml");
        suites.add("testng-suites/sanity.xml");
        
        // Set the suite files to TestNG
        testng.setTestSuites(suites);
        
        // Run the test suites
        testng.run();
        
        // Display completion information
        System.out.println("[INFO] All Test Suites Execution Completed");
    }
}
