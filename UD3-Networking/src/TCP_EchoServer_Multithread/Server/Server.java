package TCP_EchoServer_Multithread.Server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    static void main() throws IOException {

        // Inicializo el servidor
        try(ServerSocket serverSocket = new ServerSocket(6666)) {
            System.out.println("Servidor escuchando en 6666");

            while (true) {
                // Espero a recibir clientes
                try {
                    Socket clienteSocket = serverSocket.accept();
                    System.out.println("Cliente conectado");
                    // Delegate this socket to a new thread
                    new Thread(new ClientHandler(clienteSocket)).start();

                } catch (Exception e) {
                    System.out.println("Error inesperado con el cliente");
                }
            } //end of the loop
        // try-with-resources ServerSocket
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
