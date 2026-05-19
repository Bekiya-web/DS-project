package com.chat.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import rmi_chat.ChatServerInterface;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * JavaFX Controller for Chat UI
 */
public class ChatController {

    @FXML
    private VBox loginBox;

    @FXML
    private VBox chatBox;

    @FXML
    private TextField usernameField;

    @FXML
    private Button connectButton;

    @FXML
    private TextArea messageArea;

    @FXML
    private TextField messageField;

    @FXML
    private Button sendButton;

    @FXML
    private Label statusLabel;

    private ChatServerInterface chatServer;
    private ChatClientImpl chatClient;
    private String username;

    @FXML
    public void initialize() {
        // Initially show login, hide chat
        chatBox.setVisible(false);
        chatBox.setManaged(false);
        
        // Set up enter key handlers
        usernameField.setOnAction(e -> handleConnect());
        messageField.setOnAction(e -> handleSendMessage());
    }

    @FXML
    private void handleConnect() {
        username = usernameField.getText().trim();
        
        if (username.isEmpty()) {
            showAlert("Error", "Please enter a username");
            return;
        }

        try {
            // Connect to RMI Server
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            chatServer = (ChatServerInterface) registry.lookup("ChatServer");
            
            // Create RMI client
            chatClient = new ChatClientImpl(username, this);
            
            // Register with server
            chatServer.registerClient(chatClient);
            
            // Update UI
            loginBox.setVisible(false);
            loginBox.setManaged(false);
            chatBox.setVisible(true);
            chatBox.setManaged(true);
            
            statusLabel.setText("Connected as: " + username);
            messageArea.appendText("=== Connected to Chat Server ===\n");
            
        } catch (Exception e) {
            showAlert("Connection Error", 
                "Could not connect to RMI Server.\nMake sure the server is running on localhost:1099\n\nError: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSendMessage() {
        String message = messageField.getText().trim();
        
        if (message.isEmpty()) {
            return;
        }

        try {
            // Send message to RMI server
            chatServer.broadcastMessage(message, chatClient);
            
            // Clear input field
            messageField.clear();
            
        } catch (Exception e) {
            showAlert("Error", "Failed to send message: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Called by ChatClientImpl when receiving messages from RMI server
     */
    public void displayMessage(String message) {
        messageArea.appendText(message + "\n");
        
        // Auto-scroll to bottom
        messageArea.setScrollTop(Double.MAX_VALUE);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    /**
     * Called when window is closing
     */
    public void shutdown() {
        try {
            if (chatServer != null && chatClient != null) {
                chatServer.unregisterClient(chatClient);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
