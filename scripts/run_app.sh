#!/bin/bash

# This script builds and runs the Spring Boot application.

echo "Building Spring Boot application..."
cd "$(dirname "$0")"/..
mvn clean install -DskipTests

if [ $? -ne 0 ]; then
    echo "Maven build failed. Exiting."
    exit 1
fi

echo "Running Spring Boot application..."
java -jar target/*.jar