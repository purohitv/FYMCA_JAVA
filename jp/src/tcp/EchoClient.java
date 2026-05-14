package tcp; 

import java.io.*;
import java.net.*;

public class EchoClient {
    public static void main(String[] args) {
        String hostName = "localhost";
        int portNumber = 5000;

        System.out.println("Starting the Echo Client...");

        try (
            Socket echoSocket = new Socket(hostName, portNumber);
            
            // CRITICAL: The 'true' here enables auto-flushing over the network
            PrintWriter out = new PrintWriter(echoSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(echoSocket.getInputStream()));
            
            // CRITICAL FIX: Using BufferedReader instead of Scanner for Eclipse console compatibility
            BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
        ) {
            System.out.println("Connected to the server! Type a message and press Enter (Type 'bye' to quit).");
            System.out.print("> ");

            String userInput;
            
            // Read continuously from your keyboard
            while ((userInput = stdIn.readLine()) != null) {
                
                // Send message to the server
                out.println(userInput);
                
                // Read the server's echo response and print it
                String serverResponse = in.readLine();
                System.out.println(serverResponse);
                
                // Quit if the user typed 'bye'
                if (userInput.equalsIgnoreCase("bye")) {
                    break;
                }
                
                // Print the prompt arrow for the next message
                System.out.print("> ");
            }
        } catch (UnknownHostException e) {
            System.err.println("Don't know about host " + hostName);
        } catch (IOException e) {
            System.err.println("Couldn't get I/O for the connection to " + hostName);
            System.err.println("Make sure the Server is running first!");
        }
    }
}