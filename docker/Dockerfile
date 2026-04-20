# Dockerfile for Amazon Automation Testing Framework
# This file creates a Docker image for running tests in containers

# Use official Java runtime as base image
FROM openjdk:17-jdk-slim

# Set working directory in container
WORKDIR /app

# Install Maven
RUN apt-get update && \
    apt-get install -y maven && \
    apt-get clean

# Install Chrome browser for Selenium testing
RUN apt-get update && \
    apt-get install -y chromium-browser && \
    apt-get clean

# Copy project files to container
COPY . /app

# Build the project
RUN mvn clean install -DskipTests

# Set entry point for test execution
ENTRYPOINT ["mvn", "clean", "test", "-Dsuitexml=testng-suites/smoke.xml"]

# Build command:
# docker build -t amazon-automation:latest .
#
# Run command:
# docker run -v $(pwd)/reports:/app/reports amazon-automation:latest
