@echo off
REM RiftLink P2P Application Launcher for Windows

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 17 or higher
    pause
    exit /b 1
)

REM Check if JAR exists
set JAR_FILE=target\p2p-1.0.0.jar
if not exist %JAR_FILE% (
    echo JAR file not found. Building application...
    
    REM Try to use Maven
    mvn -version >nul 2>&1
    if %errorlevel% equ 0 (
        mvn clean package -DskipTests
    ) else if exist apache-maven-3.8.8\bin\mvn.cmd (
        call apache-maven-3.8.8\bin\mvn.cmd clean package -DskipTests
    ) else (
        echo Error: Maven not found. Please install Maven
        pause
        exit /b 1
    )
)

REM Run the application
if "%~1"=="" (
    echo Starting RiftLink P2P as bootstrap node...
    java -jar %JAR_FILE%
) else (
    echo Starting RiftLink P2P, connecting to %1...
    java -jar %JAR_FILE% %1
)

pause