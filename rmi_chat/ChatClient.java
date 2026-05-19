package rmi_chat;

import java.rmi.Naming;
import java.util.Scanner;

/**
 * Main application to start the RMI Client.
 */
public class ChatClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        try {
            // 1. Lookup the remote server object in the RMI registry using its bound name
            String serverURL = "rmi://localhost/ChatServer";
            ChatServerInterface server = (ChatServerInterface) Naming.lookup(serverURL);

            // 2. Create the client callback object that the server will use to push messages
            ChatClientImpl client = new ChatClientImpl(username);

            // 3. Register the client with the server
            server.registerClient(client);
            System.out.println("Connected to the chat server! Type your messages below (or type 'exit' to quit).");

            // 4. Main loop to read user input from the console and send messages
            while (true) {
                String input = scanner.nextLine();
                
                if (input.equalsIgnoreCase("exit")) {
                    // Unregister gracefully before exiting
                    server.unregisterClient(client);
                    System.out.println("Disconnected from server.");
                    break;
                }
                
                // Call the remote method to broadcast the message
                server.broadcastMessage(input, client);
            }
            
            // Exit the program
            System.exit(0);

        } catch (Exception e) {
            System.err.println("Chat Client Exception:");
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
