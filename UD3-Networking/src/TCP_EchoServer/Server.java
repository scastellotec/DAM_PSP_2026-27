package TCP_EchoServer;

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
                try (Socket clienteSocket = serverSocket.accept()) {
                    System.out.println("Cliente conectado");

                    // Abro los buffers de comunicacion con el cliente
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(clienteSocket.getInputStream()));
                    PrintWriter out = new PrintWriter(
                            new OutputStreamWriter(clienteSocket.getOutputStream()), true);

                    // Empiezo el protocolo con el cliente
                    String mensajeRecibido = in.readLine();

                    System.out.println("Msg received: " + mensajeRecibido);

                    out.println(mensajeRecibido.toUpperCase());

                    //try-with-resources clienteSocket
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
