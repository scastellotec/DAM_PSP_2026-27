package Server;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.ExecutorService;

public class ClientHandler implements Runnable{

    // Principal point of communication
    private Socket clientSocket;

    // Input and Output Stream
    private BufferedReader input;
    private PrintWriter output;

    public ClientHandler(Socket clientSocket) throws IOException {
        this.clientSocket = clientSocket;

        input = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));
        output = new PrintWriter(
                new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8), true);
    }

    @Override
    public void run() {

        // Generate the random number
        int randomNumber = new Random().nextInt(1000);

        // Keep track of attempr numbers
        int numberAttempts = 1;
        boolean numberRight = false;

        try {

            while(!numberRight) {
                // Send a message to the client
                output.println("Try to guess the numbner, attempt number: "+numberAttempts + " DEBUG tip: "+randomNumber);

                // Wait response from the client
                int numberGuessed = Integer.parseInt(input.readLine());
                System.out.println("Number client: "+numberGuessed + " "+Thread.currentThread().getName());

                // Determine whether the number is right or wrong
                if (numberGuessed == randomNumber) {
                    output.println("Congrats!!! Your guess is right");
                    numberRight = true;
                }else {
                    output.println("Ohhhh, wrong number. Nice try");
                    numberAttempts++;
                }
            }

            output.println("You needed: "+numberAttempts+" attempts");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                input.close();
                output.close();
                clientSocket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
