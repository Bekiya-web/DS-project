package rmi_chat;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Optional;

/**
 * JavaFX Frontend Client for the RMI Chat System.
 * Fully compatible with the existing running ChatServer.
 */
public class ChatGUIClient extends Application {

    private TextArea chatArea;
    private TextField inputField;
    private Button sendButton;
    
    // RMI Remote objects
    private ChatServerInterface server;
    private ChatClientInterface clientCallback;
    private String username;

    @Override
    public void start(Stage primaryStage) {
        // 1. Prompt the user to enter a username on start
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Login");
        dialog.setHeaderText("Welcome to RMI Chat");
        dialog.setContentText("Enter your username:");
        
        Optional<String> result = dialog.showAndWait();
        if (!result.isPresent() || result.get().trim().isEmpty()) {
            System.out.println("No username entered. Exiting.");
            System.exit(0);
        }
        username = result.get().trim();

        // 2. Build the JavaFX GUI components
        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        // Add some basic styling
        chatArea.setStyle("-fx-font-family: 'monospace'; -fx-font-size: 14px;");

        inputField = new TextField();
        inputField.setPromptText("Type your message here...");
        
        sendButton = new Button("Send");
        sendButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox bottomBox = new HBox(10, inputField, sendButton);
        bottomBox.setPadding(new Insets(10));
        HBox.setHgrow(inputField, Priority.ALWAYS);

        BorderPane root = new BorderPane();
        root.setCenter(chatArea);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 500, 400);
        primaryStage.setTitle("RMI Chat - " + username);
        primaryStage.setScene(scene);
        
        // 3. Connect to the already running RMI Server
        if (!connectToServer()) {
            showAlert("Connection Error", "Could not connect to the RMI server.");
            System.exit(1);
        }

        // 4. Set up Event Handlers
        sendButton.setOnAction(e -> sendMessage());
        inputField.setOnAction(e -> sendMessage()); // Allow pressing Enter to send

        // Handle window close event to unregister cleanly
        primaryStage.setOnCloseRequest(e -> disconnect());
        
        primaryStage.show();
    }
    
    /**
     * Connects to the RMI Server and registers the callback.
     */
    private boolean connectToServer() {
        try {
            // Note: Connecting to "ChatServer" to be compatible with the running backend.
            server = (ChatServerInterface) Naming.lookup("rmi://localhost/ChatServer");
            
            // Create the callback implementation
            clientCallback = new GUIClientCallback(username, this);
            
            // Register client with the server
            server.registerClient(clientCallback);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Sends the message to the RMI server.
     */
    private void sendMessage() {
        String text = inputField.getText().trim();
        if (!text.isEmpty()) {
            try {
                // Call the remote method. The server handles adding the timestamp.
                server.broadcastMessage(text, clientCallback);
                
                // Clear the input field after sending
                inputField.clear();
            } catch (RemoteException e) {
                showAlert("Error", "Failed to send message: " + e.getMessage());
            }
        }
    }
    
    /**
     * Gracefully unregisters the client from the server upon exiting.
     */
    private void disconnect() {
        try {
            if (server != null && clientCallback != null) {
                server.unregisterClient(clientCallback);
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        System.exit(0);
    }

    /**
     * Thread-safe method to update the TextArea with a new message.
     * Uses Platform.runLater to ensure UI updates happen on the JavaFX Application Thread.
     */
    public void appendMessage(String message) {
        Platform.runLater(() -> chatArea.appendText(message + "\n"));
    }

    /**
     * Displays an error alert Dialog.
     */
    private void showAlert(String title, String content) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setContentText(content);
            alert.showAndWait();
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
    
    /**
     * Implementation of the ClientCallback interface.
     * Placed as an inner class so it can easily update the GUI.
     */
    private class GUIClientCallback extends UnicastRemoteObject implements ChatClientInterface {
        private final String username;
        private final ChatGUIClient gui;

        public GUIClientCallback(String username, ChatGUIClient gui) throws RemoteException {
            super();
            this.username = username;
            this.gui = gui;
        }

        @Override
        public void receiveMessage(String message) throws RemoteException {
            // Push the message to the GUI
            gui.appendMessage(message);
        }

        @Override
        public String getUsername() throws RemoteException {
            return this.username;
        }
    }
}
