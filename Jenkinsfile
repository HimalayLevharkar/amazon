# Jenkinsfile for CI/CD Pipeline
# This file defines the Jenkins pipeline for automated test execution

pipeline {
    agent any
    
    environment {
        // Environment variables for the pipeline
        JAVA_HOME = '/usr/lib/jvm/java-17-openjdk'
        MAVEN_HOME = '/usr/share/maven'
    }
    
    stages {
        stage('Checkout') {
            steps {
                echo '===== Checking out source code ====='
                checkout scm
                echo '✓ Source code checked out successfully'
            }
        }
        
        stage('Build') {
            steps {
                echo '===== Building project ====='
                sh 'mvn clean compile'
                echo '✓ Project built successfully'
            }
        }
        
        stage('Smoke Tests') {
            steps {
                echo '===== Running smoke tests ====='
                sh 'mvn test -Dsuitexml=testng-suites/smoke.xml'
                echo '✓ Smoke tests completed'
            }
        }
        
        stage('Regression Tests') {
            steps {
                echo '===== Running regression tests ====='
                sh 'mvn test -Dsuitexml=testng-suites/regression.xml'
                echo '✓ Regression tests completed'
            }
        }
        
        stage('Generate Report') {
            steps {
                echo '===== Generating test reports ====='
                // ExtentReport generation would go here
                publishHTML([
                    reportDir: 'reports/extent-report',
                    reportFiles: 'ExtentReport.html',
                    reportName: 'ExtentReport'
                ])
                echo '✓ Test reports generated'
            }
        }
    }
    
    post {
        always {
            echo '===== Pipeline execution completed ====='
            
            // Archive test results
            junit 'test-output/testng-results.xml'
            
            // Archive screenshots
            archiveArtifacts artifacts: 'reports/screenshots/**', allowEmptyArchive: true
            
            // Clean up workspace
            cleanWs()
        }
        
        success {
            echo '✓ All tests passed successfully'
            // Send success notification
        }
        
        failure {
            echo '✗ Tests failed'
            // Send failure notification
            // Send email notification
        }
    }
}
