package com.sagsontech.group.chat.serverside;

import java.net.Socket;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ClientHandler implements Runnable {
    private final Socket clientConnection;
    private String clientName;
    private BufferedReader reader;
    private PrintWriter writer;
    
    public ClientHandler(Socket clientConnection) {
        this.clientConnection = clientConnection;
    }
    
    @Override
    public void run() {
        try {
            reader = new BufferedReader(new InputStreamReader(this.clientConnection.getInputStream()));
            writer = new PrintWriter(this.clientConnection.getOutputStream(), true);
            
            this.clientName = reader.readLine();
            ChatServer.broadcastMessage("[Server] " + this.clientName + " has joined the chat");
            
            String clientMessage;
            while ((clientMessage = reader.readLine()) != null) {
                ChatServer.broadcastMessage("[" + this.clientName + "] " + clientMessage);
            }
            
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                this.clientConnection.close();
                ChatServer.broadcastMessage("[Server] " + this.clientName + " has left the chat");

                ChatServer.removeClientHandler(this);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
    public void sendMessage(String message) {
        this.writer.println(message);
    }
}
