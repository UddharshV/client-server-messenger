package server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerTransform {
    public static void main(String[] args) throws IOException {
        Socket socket = null;
        InputStreamReader inputStreamReader = null;
        OutputStreamWriter outputStreamWriter = null;
        BufferedReader bufferedReader = null;
        BufferedWriter bufferedWriter = null;

        ServerSocket serverSocket = null;
        //ServerSocket - waits for requests to come in over a network and listens on a certain port number for these connections
        serverSocket = new ServerSocket(1234);

        while (true){
            //ensures that the server is constantly running
            try{
                socket = serverSocket.accept();
                System.out.println("Client Connected");
                //accept() of the ServerSocket class waits for a client connection (the program won't advance until the client has connected
                //once connected, a Socket object is returned that can be used to communicate with the client
                inputStreamReader = new InputStreamReader(socket.getInputStream());
                outputStreamWriter = new OutputStreamWriter(socket.getOutputStream());
                bufferedReader = new BufferedReader(inputStreamReader);
                bufferedWriter = new BufferedWriter(outputStreamWriter);
                while(true){
                    //ensures that once the client is connected, the server is constantly interacting with the client until it disconnects
                    String msgFromClient = bufferedReader.readLine();
                    if (msgFromClient == null) {
                        break;
                    }
                    System.out.println("Client: " + msgFromClient);
                    msgFromClient = msgFromClient.toUpperCase();
                    bufferedWriter.write(msgFromClient);
                    bufferedWriter.newLine();
                    bufferedWriter.flush();

                    if(msgFromClient.equalsIgnoreCase("BYE"))
                     break;
                }
                System.out.println("Client Disconnected");
                socket.close();
                inputStreamReader.close();
                outputStreamWriter.close();
                bufferedReader.close();
                bufferedWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
