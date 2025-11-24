@echo off
chcp 65001 >nul
echo ========================================
echo    SpringBoot 3.x Project Generator
echo    Java 17 + SpringBoot 3.2.0
echo ========================================

echo Building project...
call mvn clean package -DskipTests

if %ERRORLEVEL% NEQ 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo Starting generator...
java -jar target/springboot-generator-1.0.0.jar

pause