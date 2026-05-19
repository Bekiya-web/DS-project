package rmi_chat;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Implementation of the chat server.
 * Extends UnicastRemoteObject to automatically export the remote object,
 * making it available to receive incoming RMI calls.
 */
public class ChatServerImpl extends UnicastRemoteObject implements ChatServerInterface {
    
    // List to keep track of all connected clients
    private final List<ChatClientInterface> clients;
    private final DateTimeFormatter timeFormatter;

    public ChatServerImpl() throws RemoteException {
        super();
        this.clients = new ArrayList<>();
        this.timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    }

    @Override
    public synchronized void registerClient(ChatClientInterface client) throws RemoteException {
        this.clients.add(client);
        String username = client.getUsername();
        System.out.println(username + " has joined the chat.");
        
        // Notify everyone that a new user has joined
        broadcastToAll("Server: " + username + " has joined the chat.");
    }

    @Override
    public synchronized void unregisterClient(ChatClientInterface client) throws RemoteException {
        String username = client.getUsername();
        if (this.clients.remove(client)) {
            System.out.println(username + " has left the chat.");
            // Notify everyone that the user has left
            broadcastToAll("Server: " + username + " has left the chat.");
        }
    }

    @Override
    public synchronized void broadcastMessage(String message, ChatClientInterface sender) throws RemoteException {
        String username = sender.getUsername();
        String time = LocalTime.now().format(timeFormatter);
        
        // Add timestamp and username to the message
        String formattedMessage = "[" + time + "] " + username + ": " + message;
        
        System.out.println("Broadcasting: " + formattedMessage);
        broadcastToAll(formattedMessage);
    }
    
    /**
     * Internal method to send a message to all connected clients.
     * Iterates through the list of clients and uses the callback method.
     * Handles dead/disconnected clients by removing them from the list.
     */
    private void broadcastToAll(String message) {
        Iterator<ChatClientInterface> iterator = clients.iterator();
        while (iterator.hasNext()) {
            ChatClientInterface client = iterator.next();
            try {
                // Push the message to the client using the callback
                client.receiveMessage(message);
            } catch (RemoteException e) {
                // If a client is unreachable (e.g., closed abruptly), remove them
                System.err.println("A client disconnected abruptly. Removing from list.");
                iterator.remove();
            }
        }
    }
}
