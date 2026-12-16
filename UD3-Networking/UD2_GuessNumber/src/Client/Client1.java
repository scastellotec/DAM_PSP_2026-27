package Client;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client1 {

    public static void main(String[] args) {

        // Try and catch with resources
        try (
                Socket socket = new Socket("localhost", 7777);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
                Scanner sc = new Scanner(System.in);
        ) {

            boolean isRight = false;
            while(!isRight) {
                System.out.println(in.readLine());
                System.out.println("Type a number: ");// 1. Show message from the server
                out.println(sc.nextLine());          // 2. Send the number we have typed
                String messageReceived = in.readLine();
                System.out.println(messageReceived);   // 3. Show the answer from the server
                if(messageReceived.startsWith("Congrats"))
                    isRight = true;
            }

        } catch (IOException e) {
            System.out.println("Communication error: " + e.getMessage());
        }

    }

}
