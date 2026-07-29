package io.github.harvirrajasanci.sprout.core;

import java.net.ServerSocket;
import java.net.Socket;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.UnknownHostException;

import java.io.BufferedReader;
import java.io.InputStreamReader;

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

        } catch(UnknownHostException u) {
            System.out.println(u);
            return;
        } catch (IOException i) {
            System.out.println(i);
            return;
        } finally {

        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

        String requestLine = null;
        try {
            requestLine = reader.readLine();
            System.out.println("Received: " + requestLine);
        } catch (IOException i) {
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
