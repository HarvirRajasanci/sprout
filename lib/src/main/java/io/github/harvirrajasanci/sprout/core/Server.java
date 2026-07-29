package io.github.harvirrajasanci.sprout.core;

import java.net.ServerSocket;
import java.net.Socket;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import io.github.harvirrajasanci.sprout.http.Request;

public class Server {
    private ServerSocket     serverSocket;
    private Socket           clientSocket;
    private DataInputStream  inputStream;
    private DataOutputStream outputStream;

    public Server(final int port){
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("Server listening on port " + port);

            clientSocket = serverSocket.accept();

            inputStream = new DataInputStream(clientSocket.getInputStream());
            outputStream = new DataOutputStream(clientSocket.getOutputStream());

        } catch (IOException i) {
            System.out.println(i);
            return;
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

        try {
            Request request = Request.parse(reader);
            System.out.println("Method: " + request.getMethod());
            System.out.println("Path: " + request.getPath());
            System.out.println("Headers: " + request.getHeaders());
        } catch(IOException i) {
            System.out.println(i);
        }

        String response = "HTTP/1.1 200 OK\r\nContent-Length: 13\r\n\r\nHello, World!";
        try {
            outputStream.writeBytes(response);
        } catch (IOException i) {
            System.out.println(i);
        }

        try {
            inputStream.close();
            outputStream.close();
            clientSocket.close();
            serverSocket.close();
        } catch(IOException i) {
            System.out.println(i);
        }
    }

    public static void main(String[] args){
        Server server = new Server(8080);
    }
}
