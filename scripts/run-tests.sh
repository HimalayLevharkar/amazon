#!/bin/bash
# ============================================
# Test Execution Script for Linux/Mac
# ============================================
# This script runs the Selenium automation tests on Linux/Mac platforms

echo "============================================"
echo "Amazon Automation Testing Framework"
echo "============================================"

# Set Maven command
MVN_CMD="mvn"

# Display system information
echo ""
echo "Current Directory: $(pwd)"
echo ""

# Run smoke tests (Quick validation)
echo "Running Smoke Tests..."
$MVN_CMD clean test -Dsuitexml=testng-suites/smoke.xml

# Check if tests passed
if [ $? -eq 0 ]; then
    echo "Smoke tests completed successfully"
else
    echo "Smoke tests failed"
fi

# Run regression tests (Complete coverage)
echo ""
echo "Running Regression Tests..."
$MVN_CMD clean test -Dsuitexml=testng-suites/regression.xml

# Display completion message
echo ""
echo "Test execution completed!"
