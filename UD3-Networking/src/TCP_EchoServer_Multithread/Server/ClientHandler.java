package TCP_EchoServer_Multithread.Server;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable{

    private Socket clientSocket;

    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {

        try {
            // Abro los buffers de comunicacion con el cliente
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    new OutputStreamWriter(clientSocket.getOutputStream()), true);

            // Empiezo el protocolo con el cliente
            String mensajeRecibido = in.readLine();

            System.out.println("Msg received: " + mensajeRecibido);

            out.println(mensajeRecibido.toUpperCase());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
