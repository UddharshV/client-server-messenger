package client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Socket socket = null;
        //To communicate over a socket connection -> streams
        //Streams: Sequence of data - character (usually used with text files) and byte (usually used with images or binary files) streams
        //Input Stream: Reads data from a source
        InputStreamReader inputStreamReader = null; //Bridge from Byte to Character Streams - Wrapper Class
        //Output Stream: Sends data to the server
        OutputStreamWriter outputStreamWriter = null; //Bridge from Byte to Character Streams - Wrapper Class
        //Buffers - Make reads and writes faster by using a buffer - Improves Efficiency
        //BufferedReader -> Wraps the InputStreamReader
        //When the buffer is full, it flushes the data to the underlying InputStreamReader at once
        //Buffers are normally used with large text files because the buffer flushes when full
        BufferedReader bufferedReader = null;
        //BufferedWriter -> Wraps the OutputStreamWriter
        //When the buffer is full, it flushes the data to the underlying OutputStreamReader at once
        BufferedWriter bufferedWriter = null;

        //In Java
        //Character Streams - End with Reader or Writer
        //Byte Streams - End with Stream

        try{
            socket = new Socket("localhost", 1234);

            inputStreamReader = new InputStreamReader(socket.getInputStream());
            outputStreamWriter = new OutputStreamWriter(socket.getOutputStream());

            bufferedReader = new BufferedReader(inputStreamReader);
            bufferedWriter = new BufferedWriter(outputStreamWriter);

            //Input Stream to take keyboard input
            Scanner sc = new Scanner(System.in);

            while(true){
                String msgToSend = sc.nextLine();
                //nextLine() - leaves the line separator (\n) out of the String it returns
                bufferedWriter.write(msgToSend);
                bufferedWriter.newLine();
                //newLine() writes a line separator to the underlying streams
                bufferedWriter.flush();
                //Here, we want to flush when the return/enter key is pressed, not when the buffer is full for readability purposes
                System.out.println("Server: " + bufferedReader.readLine());
                //readLine reads a line of text (\n or \r or \r\n)

                if(msgToSend.equalsIgnoreCase(("BYE")))
                    break;
            }

        }catch (IOException e) {
            e.printStackTrace();
        }finally {
            try{
                if(socket!=null)
                    socket.close();
                if(inputStreamReader!=null)
                    inputStreamReader.close();
                if(outputStreamWriter!=null)
                    outputStreamWriter.close();
                if(bufferedReader!=null)
                    bufferedReader.close();
                if(bufferedWriter!=null)
                    bufferedWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
