package com.chat.javafx;

import javafx.application.Platform;
import rmi_chat.ChatClientInterface;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * RMI Client implementation for JavaFX
 * Receives messages from RMI server and updates UI
 */
public class ChatClientImpl extends UnicastRemoteObject implements ChatClientInterface {
    
    private final String username;
    private final ChatController controller;

    public ChatClientImpl(String username, ChatController controller) throws RemoteException {
        super();
        this.username = username;
        this.controller = controller;
    }

    @Override
    public void receiveMessage(String message) throws RemoteException {
        // Update UI on JavaFX Application Thread
        Platform.runLater(() -> controller.displayMessage(message));
    }

    @Override
    public String getUsername() throws RemoteException {
        return this.username;
    }
}
