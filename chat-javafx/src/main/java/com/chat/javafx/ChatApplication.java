package com.chat.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main JavaFX Application
 */
public class ChatApplication extends Application {

    private ChatController controller;

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/chat.fxml"));
        Scene scene = new Scene(loader.load(), 600, 500);
        
        controller = loader.getController();
        
        primaryStage.setTitle("Chat Application");
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(e -> {
            controller.shutdown();
        });
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
