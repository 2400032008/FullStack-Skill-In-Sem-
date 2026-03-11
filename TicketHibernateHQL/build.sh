#!/bin/bash
# Ticket Hibernate HQL Project - Build and Run Script for Linux/Mac

echo "========================================"
echo "  TICKET HIBERNATE HQL - Build Script"
echo "========================================"
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null
then
    echo "ERROR: Maven is not installed or not in PATH"
    echo "Please install Maven 3.6+ and add it to PATH"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null
then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java 11+ and add it to PATH"
    exit 1
fi

echo "[OK] Java and Maven found"
echo ""

# Display menu
show_menu() {
    echo "========== MENU =========="
    echo "1. Clean and Build Project"
    echo "2. Run Application"
    echo "3. Clean Build and Run"
    echo "4. Install Dependencies"
    echo "5. Generate Project Documentation"
    echo "6. Exit"
    echo "========================="
}

# Main loop
while true
do
    show_menu
    read -p "Enter your choice (1-6): " choice
    
    case $choice in
        1)
            echo ""
            echo "[Building Project...]"
            mvn clean compile
            if [ $? -eq 0 ]; then
                echo "BUILD SUCCESSFUL!"
            else
                echo "ERROR: Build failed!"
            fi
            read -p "Press Enter to continue..."
            ;;
        2)
            echo ""
            echo "[Starting Application...]"
            mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
            read -p "Press Enter to continue..."
            ;;
        3)
            echo ""
            echo "[Clean Build and Run...]"
            mvn clean install
            if [ $? -eq 0 ]; then
                echo ""
                echo "[Starting Application...]"
                mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
            else
                echo "ERROR: Build failed!"
            fi
            read -p "Press Enter to continue..."
            ;;
        4)
            echo ""
            echo "[Installing Dependencies...]"
            mvn dependency:resolve
            mvn dependency:resolve-plugins
            echo "[Dependency tree...]"
            mvn dependency:tree
            read -p "Press Enter to continue..."
            ;;
        5)
            echo ""
            echo "[Generating Documentation...]"
            mvn javadoc:javadoc
            echo "Documentation generated in target/site/apidocs/"
            read -p "Press Enter to continue..."
            ;;
        6)
            echo ""
            echo "Thank you for using Ticket Hibernate HQL Build Script!"
            echo ""
            exit 0
            ;;
        *)
            echo "Invalid option. Try again."
            ;;
    esac
    
    clear
done
