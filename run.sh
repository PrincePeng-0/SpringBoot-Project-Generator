#!/bin/bash

echo "========================================"
echo "   SpringBoot 3.x Project Generator"
echo "   Java 17 + SpringBoot 3.2.0"
echo "========================================"

echo "Building project..."
mvn clean package -DskipTests

if [ $? -ne 0 ]; then
    echo "Build failed!"
    exit 1
fi

echo "Starting generator..."
java -jar target/springboot-generator-1.0.0.jar