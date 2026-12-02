package dev.httpfileserver;

import java.net.ServerSocket;
import java.net.Socket;

public class FileServer {

    private final int port;

    public FileServer(int port) {
        this.port = port;
    }

    public void start() {
        try {
            ServerSocket server = new ServerSocket(port);
            System.out.println("Server started on port: " + port);

            while(true) {
                Socket client = server.accept();
                System.out.println("Client connected: " + client.getInetAddress());
                client.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
