@echo off
REM ============================================
REM Test Execution Script for Windows
REM ============================================
REM This script runs the Selenium automation tests on Windows platform

echo ============================================
echo Amazon Automation Testing Framework
echo ============================================

REM Set Maven command
set MVN_CMD=mvn

REM Display system information
echo.
echo Current Directory: %cd%
echo.

REM Run smoke tests (Quick validation)
echo Running Smoke Tests...
%MVN_CMD% clean test -Dsuitexml=testng-suites/smoke.xml
if %errorlevel% equ 0 (
    echo Smoke tests completed successfully
) else (
    echo Smoke tests failed
)

REM Pause to display results
pause
