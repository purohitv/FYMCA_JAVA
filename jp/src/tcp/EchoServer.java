package tcp;

import java.io.*;
import java.net.*;

public class EchoServer {
    public static void main(String[] args) {
        int portNumber = 5000;

        System.out.println("Starting the Echo Server...");

        try (
            ServerSocket serverSocket = new ServerSocket(portNumber);
        ) {
            System.out.println("Server is running and waiting for a client on port " + portNumber);

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected successfully!");

            try (
                // CRITICAL: The 'true' here enables auto-flushing
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            ) {
                String inputLine;
                
                // Read messages from the client
                while ((inputLine = in.readLine()) != null) {
                    System.out.println("Received from client: " + inputLine);
                    
                    // Echo the message back to the client
                    out.println("Server Echo: " + inputLine);
                    
                    if (inputLine.equalsIgnoreCase("bye")) {
                        System.out.println("Client disconnected.");
                        break;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Exception caught when trying to listen on port " + portNumber);
            System.out.println(e.getMessage());
        }
    }
}