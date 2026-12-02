package dev.httpfileserver;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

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
                Socket client = server.accept(); // Server nimmt Verbindung von Client an
                System.out.println("Client connected: " + client.getInetAddress());

                BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
                String[] httpHeader = reader.readLine().split(" "); // hier bekommen wir den http header und extrahieren den angeforderte Datei mit split
                String requestedFile = httpHeader[1].substring(1); //substring sorgt dafür das der erste char weggelassen wird, erstes / wird nicht benötigt
                System.out.println("client requested file: " + requestedFile);

                File file = new File(requestedFile);
                OutputStream output = client.getOutputStream();

                if (file.exists()) { // check ob die angeforderte Datei überhaupt exsistiert

                    FileInputStream fileinput = new FileInputStream(file);

                    String header = "HTTP/1.1 200 OK\r\n" // wird schreiben die http response erstmal als string
                            + "Content-Type: application/octet-stream\r\n"
                            + "Content-Length: " + file.length() + "\r\n"
                            + "Content-Disposition: attachment; filename=\"" // In der Zeile "attachment" sagen wir dem Browser das er downloaden soll
                            + file.getName() + "\"\r\n"
                            + "Connection: close\r\n"
                            + "\r\n";

                    output.write(header.getBytes(StandardCharsets.UTF_8)); // über Outputstream schicken wir http response an
                    fileinput.transferTo(output); // hier geben wir client die eingelesene Datei

                } else {
                    String response = "HTTP/1.1 404 Not Found\r\n"
                            + "Content-Type: text/plain\r\n"
                            + "Content-Length: 14\r\n"
                            + "Connection: close\r\n"
                            + "\r\n"
                            + "File not found";

                    output.write(response.getBytes(StandardCharsets.UTF_8));
                }

                client.close(); // schließt die Verbindung
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
