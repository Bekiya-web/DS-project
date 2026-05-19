package rmi_chat;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * The callback interface that the server uses to send messages back to the client.
 * This must extend java.rmi.Remote.
 */
public interface ChatClientInterface extends Remote {
    /**
     * Receives a message from the server.
     * @param message The message content.
     * @throws RemoteException If an RMI communication error occurs.
     */
    void receiveMessage(String message) throws RemoteException;
    
    /**
     * Gets the username of the client.
     * @return The username.
     * @throws RemoteException If an RMI communication error occurs.
     */
    String getUsername() throws RemoteException;
}
