package rmi_chat;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * The remote interface that clients use to interact with the server.
 * This must extend java.rmi.Remote.
 */
public interface ChatServerInterface extends Remote {
    /**
     * Registers a new client with the server.
     * @param client The client callback interface.
     * @throws RemoteException If an RMI communication error occurs.
     */
    void registerClient(ChatClientInterface client) throws RemoteException;
    
    /**
     * Unregisters a client from the server (e.g., when they disconnect).
     * @param client The client callback interface.
     * @throws RemoteException If an RMI communication error occurs.
     */
    void unregisterClient(ChatClientInterface client) throws RemoteException;
    
    /**
     * Broadcasts a message to all connected clients.
     * @param message The message to broadcast.
     * @param sender The client sending the message.
     * @throws RemoteException If an RMI communication error occurs.
     */
    void broadcastMessage(String message, ChatClientInterface sender) throws RemoteException;
}
