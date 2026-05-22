package com.sagsontech.group.chat.serverside;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class ChatServer {
    private final ServerSocket serverSocket;
    private static final int PORT = 5000;
    private static final Set<ClientHandler> CLIENT_HANDLERS = new HashSet<>();
    
    public ChatServer(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }
    
    public void startServer() {
        try {
            while (true) {
                Socket newClientConnection = this.serverSocket.accept();
                
                ClientHandler clientHandler = new ClientHandler(newClientConnection);
                Thread clientHandlerThread = new Thread(clientHandler);
                addClientHandler(clientHandler);
                clientHandlerThread.start();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    
    public void addClientHandler(ClientHandler newClientHandler) {
        CLIENT_HANDLERS.add(newClientHandler);
    }
    
    public static void removeClientHandler(ClientHandler clientHandler) {
        CLIENT_HANDLERS.remove(clientHandler);
    }
    
    public static void broadcastMessage(String message) {
        for (ClientHandler clientHandler : CLIENT_HANDLERS) {
            clientHandler.sendMessage(message);
        }
    }
    
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            ChatServer chatServer = new ChatServer(serverSocket);
            
            System.out.println("Server has started...");
            chatServer.startServer();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
