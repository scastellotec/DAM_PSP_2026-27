package Server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class MainServer {

    public static void main(String[] args) throws IOException {

        // Open Server port
        ServerSocket serverSocket = new ServerSocket(7777);

        // Manages the execution of the threads
        ExecutorService executor = Executors.newFixedThreadPool(10);

        // Forever be listening to a new client and accept
        while(true) {
            try {
                // Accept connections from remote clients
                Socket clientSocket = serverSocket.accept();
                // SUbmit to the executor the Runnable to be executed
                executor.submit(new ClientHandler(clientSocket));
            }catch (Exception e){
                System.out.println("Error, espero nuevo cliente");
            }
        }


    }
}
