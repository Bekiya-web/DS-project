#!/bin/bash

# Run JavaFX Chat Application

echo "🚀 Starting JavaFX Chat Application..."
echo ""

# Check if RMI server is running
if ! lsof -i :1099 > /dev/null 2>&1; then
    echo "⚠️  RMI Server is not running!"
    echo ""
    echo "Starting RMI Server..."
    nohup java rmi_chat.ChatServer > logs-rmi.log 2>&1 &
    RMI_PID=$!
    echo "RMI Server started (PID: $RMI_PID)"
    sleep 2
else
    echo "✅ RMI Server is already running"
fi

echo ""
echo "🎨 Launching JavaFX Client..."
echo ""

cd chat-javafx
mvn clean javafx:run

cd ..
