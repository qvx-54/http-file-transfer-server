package dev.httpfileserver;

public class Main {

    public static void main(String[] args) {
        FileServer fileserver = new FileServer(8080);
        fileserver.start();
    }
}
