package rmi_chat;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementation of the client callback interface.
 * Extends UnicastRemoteObject so the server can invoke its methods remotely.
 */
public class ChatClientImpl extends UnicastRemoteObject implements ChatClientInterface {
    
    private final String username;

    public ChatClientImpl(String username) throws RemoteException {
        super();
        this.username = username;
    }

    @Override
    public void receiveMessage(String message) throws RemoteException {
        // Display the received message to the console in real-time
        System.out.println(message);
    }

    @Override
    public String getUsername() throws RemoteException {
        return this.username;
    }
}
