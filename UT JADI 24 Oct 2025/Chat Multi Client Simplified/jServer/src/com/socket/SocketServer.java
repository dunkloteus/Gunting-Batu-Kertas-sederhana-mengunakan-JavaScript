package com.socket;

import java.io.*;
import java.net.*;

public class SocketServer implements Runnable {
    public ServerThread clients[];
    public ServerSocket server = null;
    public Thread thread = null;
    public int clientCount = 0, port = 13000;
    public ServerFrame ui;
    public Database db;

    public SocketServer(ServerFrame frame){
        clients = new ServerThread[50];
        ui = frame;
        db = new Database(ui.filePath);

        try {
            server = new ServerSocket(port);
            port = server.getLocalPort();
            ui.jTextArea1.append("Server started. IP : " + InetAddress.getLocalHost() + ", Port : " + server.getLocalPort());
            start(); 
        } catch(IOException ioe) {  
            ui.jTextArea1.append("Cannot bind to port : " + port + "\nRetrying"); 
            ui.RetryStart(0);
        }
    }

    // Lanjutkan semua method seperti sebelumnya
    // handle(), Announce(), remove(), addThread() dll.
}
