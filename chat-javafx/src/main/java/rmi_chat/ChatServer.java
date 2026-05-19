package rmi_chat;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

/**
 * Main application to start the RMI Server.
 */
public class ChatServer {
    public static void main(String[] args) {
        try {
            // Start the RMI registry locally on default port 1099
            LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry started on port 1099.");

            // Instantiate the server implementation
            ChatServerImpl server = new ChatServerImpl();

            // Bind the server object to the registry with the unique name "ChatServer"
            // Clients will use this name to look up the server
            Naming.rebind("rmi://localhost/ChatServer", server);

            System.out.println("Chat Server is ready and waiting for clients...");
        } catch (Exception e) {
            System.err.println("Chat Server Exception:");
            e.printStackTrace();
        }
    }
}
