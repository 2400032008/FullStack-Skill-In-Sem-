@echo off
REM Ticket Hibernate HQL Project - Build and Run Script for Windows
REM This script builds and runs the Hibernate HQL project

setlocal enabledelayedexpansion

echo ========================================
echo   TICKET HIBERNATE HQL - Build Script
echo ========================================
echo.

REM Check if Maven is installed
mvn -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven 3.6+ and add it to PATH
    pause
    exit /b 1
)

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11+ and add it to PATH
    pause
    exit /b 1
)

echo [OK] Java and Maven found
echo.

REM Display menu
:menu
echo ========== MENU ==========
echo 1. Clean and Build Project
echo 2. Run Application
echo 3. Clean Build and Run
echo 4. Install Dependencies
echo 5. Generate Project Documentation
echo 6. Exit
echo =========================
set /p choice="Enter your choice (1-6): "

if "%choice%"=="1" goto build
if "%choice%"=="2" goto run
if "%choice%"=="3" goto cleanrun
if "%choice%"=="4" goto dependencies
if "%choice%"=="5" goto docs
if "%choice%"=="6" goto end
echo Invalid option. Try again.
goto menu

:build
echo.
echo [Building Project...]
mvn clean compile
if errorlevel 1 (
    echo ERROR: Build failed!
    pause
    goto menu
)
echo BUILD SUCCESSFUL!
pause
goto menu

:run
echo.
echo [Starting Application...]
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
pause
goto menu

:cleanrun
echo.
echo [Clean Build and Run...]
mvn clean install
if errorlevel 1 (
    echo ERROR: Build failed!
    pause
    goto menu
)
echo.
echo [Starting Application...]
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
pause
goto menu

:dependencies
echo.
echo [Installing Dependencies...]
mvn dependency:resolve
mvn dependency:resolve-plugins
echo [Dependency tree...]
mvn dependency:tree
pause
goto menu

:docs
echo.
echo [Generating Documentation...]
mvn javadoc:javadoc
echo Documentation generated in target/site/apidocs/
pause
goto menu

:end
echo.
echo Thank you for using Ticket Hibernate HQL Build Script!
echo.
pause
exit /b 0
