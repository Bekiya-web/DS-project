# 💬 JavaFX Chat Application with RMI

A distributed real-time chat application built with **JavaFX** desktop client and **Java RMI** server.

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    PRESENTATION TIER                         │
│  JavaFX Desktop Application                                  │
│  - Native window UI                                          │
│  - Direct RMI Client                                         │
│  - Real-time updates via RMI callbacks                       │
└────────────────────┬────────────────────────────────────────┘
                     │ Java RMI (Direct)
                     ↓
┌─────────────────────────────────────────────────────────────┐
│                    BUSINESS TIER                             │
│  RMI Chat Server (Port 1099)                                 │
│  - Chat Logic                                                │
│  - Client Management                                         │
│  - Message Broadcasting                                      │
└─────────────────────────────────────────────────────────────┘
```

**Simple 2-tier architecture with direct RMI communication!**

---

## 📋 Prerequisites

- **Java 21** or higher
- **Maven 3.6+**

---

## 🚀 Quick Start

### One Command to Run:

```bash
./run-javafx.sh
```

This will:
1. Start RMI Server (if not running)
2. Launch JavaFX desktop application

---

## 📁 Project Structure

```
chat-application/
├── rmi_chat/                          # RMI Chat Server
│   ├── ChatServer.java                # Main RMI server
│   ├── ChatServerImpl.java            # Server implementation
│   ├── ChatServerInterface.java       # RMI server interface
│   └── ChatClientInterface.java       # RMI client interface
│
├── chat-javafx/                       # JavaFX Desktop Client
│   ├── pom.xml                        # Maven + JavaFX config
│   └── src/
│       ├── main/java/
│       │   ├── com/chat/javafx/
│       │   │   ├── ChatApplication.java      # Main app
│       │   │   ├── ChatController.java       # UI controller
│       │   │   └── ChatClientImpl.java       # RMI client
│       │   └── rmi_chat/                     # RMI interfaces
│       └── main/resources/
│           └── chat.fxml                      # UI layout
│
├── run-javafx.sh                      # Startup script
├── test-javafx-multiuser.sh           # Multi-user test script
└── README.md                          # This file
```

---

## 🎮 Usage

### Starting the Application

```bash
./run-javafx.sh
```

### Using the Chat

1. **Enter username** (e.g., "Alice")
2. **Press Enter** or click "Connect"
3. **Type message** in bottom field
4. **Press Enter** or click "Send"

### Multiple Users

To test with multiple users, open multiple instances:

**Method 1: Automated (Easiest)**
```bash
./test-javafx-multiuser.sh
```
Opens 3 windows automatically!

**Method 2: Manual (3 Terminals)**
```bash
# Terminal 1
cd chat-javafx && mvn javafx:run

# Terminal 2
cd chat-javafx && mvn javafx:run

# Terminal 3
cd chat-javafx && mvn javafx:run
```

**Method 3: Build JAR**
```bash
cd chat-javafx
mvn clean package
java -jar target/javafx-client-1.0-SNAPSHOT.jar
```
Run the JAR command multiple times for multiple users!

---

## ✨ Features

✅ **Desktop Application** - Native window, no browser needed  
✅ **Direct RMI Connection** - Simple 2-tier architecture  
✅ **Real-time Messaging** - Instant message delivery  
✅ **Join Notifications** - See when users join/leave  
✅ **Timestamps** - Messages show time sent  
✅ **Auto-scroll** - Chat scrolls to latest message  
✅ **Modern Dark UI** - Beautiful color scheme  
✅ **Enter Key Support** - Press Enter to connect/send  
✅ **Clean Shutdown** - Properly unregisters from server  

---

## 🔧 Manual Setup

### Step 1: Start RMI Server

```bash
java rmi_chat.ChatServer
```

You should see:
```
RMI Registry started on port 1099.
Chat Server is ready and waiting for clients...
```

### Step 2: Launch JavaFX Client

```bash
cd chat-javafx
mvn javafx:run
```

---

## 📦 Building

### Compile

```bash
cd chat-javafx
mvn clean compile
```

### Run

```bash
mvn javafx:run
```

### Package as JAR

```bash
mvn clean package
```

Creates: `target/javafx-client-1.0-SNAPSHOT.jar`

### Run JAR

```bash
java -jar target/javafx-client-1.0-SNAPSHOT.jar
```

---

## 🔧 Configuration

### Change RMI Server Location

Edit `chat-javafx/src/main/java/com/chat/javafx/ChatController.java`:

```java
Registry registry = LocateRegistry.getRegistry("localhost", 1099);
```

Change `"localhost"` and `1099` to your server address.

---

## 🎨 UI Customization

Edit `chat-javafx/src/main/resources/chat.fxml` to customize:
- Colors
- Fonts
- Layout
- Spacing
- Window size

---

## 🐛 Troubleshooting

### "Could not connect to RMI Server"

**Problem:** RMI server not running

**Solution:**
```bash
java rmi_chat.ChatServer
```

---

### "Module not found" errors

**Problem:** JavaFX modules not configured

**Solution:** Use Maven to run:
```bash
mvn javafx:run
```

---

### Application won't start

**Check:**
1. Java 21 installed: `java -version`
2. Maven installed: `mvn -version`
3. RMI server running: `lsof -i :1099`

---

### Messages not appearing

**Check:**
1. RMI server is running
2. No firewall blocking port 1099
3. Check console for errors

---

## 📚 Technology Stack

- **Java 21** - Programming language
- **JavaFX 21** - UI framework
- **Maven** - Build tool
- **RMI** - Remote communication
- **FXML** - UI layout

---

## 🎯 Advantages

✅ **Simple Architecture** - 2-tier, no middleware  
✅ **Native Desktop** - Real application feel  
✅ **Direct RMI** - Fast, no protocol translation  
✅ **Fewer Dependencies** - Just Java and Maven  
✅ **Better Performance** - Native Java execution  
✅ **Single JAR** - Easy distribution  
✅ **Offline Capable** - No web server needed  

---

## 📖 Documentation

- **[JAVAFX-GUIDE.md](JAVAFX-GUIDE.md)** - Complete guide
- **[JAVAFX-MULTIUSER.md](JAVAFX-MULTIUSER.md)** - Multi-user testing
- **[MULTIUSER-QUICK.md](MULTIUSER-QUICK.md)** - Quick reference
- **[JAVAFX-SUMMARY.md](JAVAFX-SUMMARY.md)** - Project summary

---

## 🔐 Security Notes

⚠️ **This is a development setup!**

For production deployment:
- [ ] Add authentication/authorization
- [ ] Use SSL/TLS for RMI
- [ ] Implement rate limiting
- [ ] Add input validation and sanitization
- [ ] Set up proper error handling
- [ ] Add logging and monitoring
- [ ] Use environment variables for configuration
- [ ] Implement proper session management

---

## 🎓 Learning Outcomes

This project demonstrates:
- **Desktop Application Development** - JavaFX UI
- **Distributed Systems** - RMI communication
- **Real-time Communication** - Message broadcasting
- **Client-Server Architecture** - 2-tier design
- **Event-Driven Programming** - UI callbacks
- **Remote Method Invocation** - Java RMI

---

## 🚀 Quick Commands

```bash
# Start everything
./run-javafx.sh

# Test with multiple users
./test-javafx-multiuser.sh

# Build JAR
cd chat-javafx && mvn clean package

# Run JAR
java -jar chat-javafx/target/javafx-client-1.0-SNAPSHOT.jar
```

---

## 📝 Message Format

### Regular Messages:
```
[HH:mm:ss] username: message content
```

### System Messages:
```
Server: username has joined the chat.
Server: username has left the chat.
```

---

## ✅ Project Status

**Status:** ✅ Complete and Operational

**Components:**
- ✅ RMI Server - Running on port 1099
- ✅ JavaFX Client - Desktop application
- ✅ Documentation - Complete
- ✅ Scripts - Ready to use

---

## 🎉 Getting Started

1. **Clone or download** this project
2. **Run:** `./run-javafx.sh`
3. **Enter username** and connect
4. **Start chatting!**

For multiple users, run `./test-javafx-multiuser.sh`

---

**Enjoy your desktop chat application! 💬**
