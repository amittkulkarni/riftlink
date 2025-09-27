#!/bin/bash

# RiftLink P2P Application Launcher

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo -e "${RED}Error: Java is not installed or not in PATH${NC}"
    echo "Please install Java 17 or higher"
    exit 1
fi

# Check Java version
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo -e "${YELLOW}Warning: Java 17 or higher is recommended (found Java $JAVA_VERSION)${NC}"
fi

# Check if JAR exists
JAR_FILE="target/p2p-1.0.0.jar"
if [ ! -f "$JAR_FILE" ]; then
    echo -e "${YELLOW}JAR file not found. Building application...${NC}"
    
    # Try to use system Maven first
    if command -v mvn &> /dev/null; then
        mvn clean package -DskipTests
    elif [ -f "apache-maven-3.8.8/bin/mvn" ]; then
        ./apache-maven-3.8.8/bin/mvn clean package -DskipTests
    else
        echo -e "${RED}Error: Maven not found. Please install Maven or use the portable version${NC}"
        exit 1
    fi
fi

# Run the application
if [ $# -eq 0 ]; then
    echo -e "${GREEN}Starting RiftLink P2P as bootstrap node...${NC}"
    java -jar "$JAR_FILE"
else
    echo -e "${GREEN}Starting RiftLink P2P, connecting to $1...${NC}"
    java -jar "$JAR_FILE" "$1"
fi