package com.sagsontech.group.chat.clientside;

import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.net.Socket;
import javax.swing.*;

public class ClientInterface extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ClientInterface.class.getName());
    private Socket socket;
    private PrintWriter writer;
    private BufferedReader reader;
    private boolean isConnected;
    
    public ClientInterface() {
        isConnected = false;
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headingLabel = new javax.swing.JLabel();
        usernameInputPanel = new javax.swing.JPanel();
        usernameLabel = new javax.swing.JLabel();
        usernameInputField = new javax.swing.JTextField();
        connectButton = new javax.swing.JButton();
        chatPanel = new javax.swing.JPanel();
        chatRoomLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        chatArea = new javax.swing.JTextArea();
        messageInputField = new javax.swing.JTextField();
        sendButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Desktop Group Chat");
        setResizable(false);

        headingLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        headingLabel.setForeground(new java.awt.Color(0, 204, 51));
        headingLabel.setText("Group Chat App");

        usernameInputPanel.setBackground(new java.awt.Color(204, 204, 204));
        usernameInputPanel.setFont(new java.awt.Font("Trebuchet MS", 0, 12)); // NOI18N

        usernameLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        usernameLabel.setText("Kindly enter your username");

        usernameInputField.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        connectButton.setBackground(new java.awt.Color(0, 204, 51));
        connectButton.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        connectButton.setForeground(new java.awt.Color(255, 255, 255));
        connectButton.setText("Connect");
        connectButton.addActionListener(this::connectButtonActionPerformed);

        javax.swing.GroupLayout usernameInputPanelLayout = new javax.swing.GroupLayout(usernameInputPanel);
        usernameInputPanel.setLayout(usernameInputPanelLayout);
        usernameInputPanelLayout.setHorizontalGroup(
            usernameInputPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(usernameInputPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(usernameInputPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(usernameInputPanelLayout.createSequentialGroup()
                        .addComponent(usernameLabel)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(usernameInputPanelLayout.createSequentialGroup()
                        .addComponent(usernameInputField, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(connectButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        usernameInputPanelLayout.setVerticalGroup(
            usernameInputPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(usernameInputPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(usernameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(usernameInputPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(connectButton, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                    .addComponent(usernameInputField))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        chatPanel.setBackground(new java.awt.Color(204, 204, 204));

        chatRoomLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        chatRoomLabel.setForeground(new java.awt.Color(0, 153, 0));
        chatRoomLabel.setText("Chat Room");

        chatArea.setBackground(new java.awt.Color(0, 0, 0));
        chatArea.setColumns(20);
        chatArea.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        chatArea.setForeground(new java.awt.Color(255, 255, 0));
        chatArea.setRows(5);
        chatArea.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        chatArea.setEnabled(false);
        jScrollPane1.setViewportView(chatArea);

        messageInputField.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        sendButton.setBackground(new java.awt.Color(0, 204, 51));
        sendButton.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        sendButton.setForeground(new java.awt.Color(255, 255, 255));
        sendButton.setText("Send");
        sendButton.addActionListener(this::sendButtonActionPerformed);

        javax.swing.GroupLayout chatPanelLayout = new javax.swing.GroupLayout(chatPanel);
        chatPanel.setLayout(chatPanelLayout);
        chatPanelLayout.setHorizontalGroup(
            chatPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(chatPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(chatPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(chatPanelLayout.createSequentialGroup()
                        .addComponent(chatRoomLabel)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(chatPanelLayout.createSequentialGroup()
                        .addComponent(messageInputField, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(sendButton, javax.swing.GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE)))
                .addContainerGap())
        );
        chatPanelLayout.setVerticalGroup(
            chatPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(chatPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(chatRoomLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(chatPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(sendButton, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                    .addGroup(chatPanelLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(messageInputField)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(chatPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(usernameInputPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(headingLabel)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(headingLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(usernameInputPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chatPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void connectButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_connectButtonActionPerformed
        if (!this.isConnected) {
            String clientName = usernameInputField.getText().trim();
            if (clientName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kindly enter the username", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                try {
                    socket = new Socket("127.0.0.1", 5000);
                    reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    writer = new PrintWriter(socket.getOutputStream(), true);
                    
                    writer.println(clientName);
                    
                    isConnected = true;
                    connectButton.setText("Disconnect");
                    usernameInputField.setEnabled(false);
                    
                    startListening();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Could not connect to the server", "Error", JOptionPane.ERROR_MESSAGE);
                    System.out.println(e.getMessage());
                }
            }
        }
        else {
            clearCache();
            usernameInputField.setText("");
            usernameInputField.setEnabled(true);
            connectButton.setText("Connect");
            
            System.exit(1);
        }
    }//GEN-LAST:event_connectButtonActionPerformed

    private void sendButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sendButtonActionPerformed
        if (isConnected && writer != null) {
            String outgoingMessage = messageInputField.getText().trim();
            if (outgoingMessage.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kindly enter a message", "Warning", JOptionPane.WARNING_MESSAGE);
            }
            
            writer.println(outgoingMessage);
            messageInputField.setText("");
        }
    }//GEN-LAST:event_sendButtonActionPerformed
    
    private void startListening() {
        if (isConnected && reader != null) {
            new Thread(() -> {
                String incomingMessage;
                try {
                    while ((incomingMessage = reader.readLine()) != null) {
                    chatArea.append("\n" + incomingMessage);
                }
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }).start();
        }
    }
    
    private void clearCache() {
        socket = null;
        writer = null;
        reader = null;
        isConnected = false;
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ClientInterface().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private static javax.swing.JTextArea chatArea;
    private static javax.swing.JPanel chatPanel;
    private static javax.swing.JLabel chatRoomLabel;
    private static javax.swing.JButton connectButton;
    private static javax.swing.JLabel headingLabel;
    private javax.swing.JScrollPane jScrollPane1;
    private static javax.swing.JTextField messageInputField;
    private static javax.swing.JButton sendButton;
    private static javax.swing.JTextField usernameInputField;
    private static javax.swing.JPanel usernameInputPanel;
    private static javax.swing.JLabel usernameLabel;
    // End of variables declaration//GEN-END:variables
}
