#!/bin/bash

# Test JavaFX with Multiple Users
# Opens 3 JavaFX windows for testing

echo "🧪 Testing JavaFX with Multiple Users"
echo ""

# Check if RMI server is running
if ! lsof -i :1099 > /dev/null 2>&1; then
    echo "Starting RMI Server..."
    nohup java rmi_chat.ChatServer > logs-rmi.log 2>&1 &
    sleep 2
    echo "✅ RMI Server started"
else
    echo "✅ RMI Server already running"
fi

echo ""
echo "🎨 Opening 3 JavaFX windows..."
echo ""
echo "Each window is a separate user:"
echo "  Window 1: Enter username 'Alice'"
echo "  Window 2: Enter username 'Bob'"
echo "  Window 3: Enter username 'Charlie'"
echo ""

cd chat-javafx

# Open 3 instances
echo "Opening Window 1..."
mvn javafx:run &
sleep 3

echo "Opening Window 2..."
mvn javafx:run &
sleep 3

echo "Opening Window 3..."
mvn javafx:run &

cd ..

echo ""
echo "✅ 3 JavaFX windows should be opening!"
echo ""
echo "Now:"
echo "  1. Enter different username in each window"
echo "  2. Click 'Connect' in each"
echo "  3. Start chatting!"
echo ""
echo "Press Ctrl+C to stop all instances"

wait
