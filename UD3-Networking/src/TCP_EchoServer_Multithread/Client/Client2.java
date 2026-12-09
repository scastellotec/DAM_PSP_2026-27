package TCP_EchoServer_Multithread.Client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client2 {

    static void main() throws IOException {

        // Inicializo la conexion
        Socket socket = new Socket("localhost", 6666);

        // Abrir los buffers de entrada y salida
        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(
                new OutputStreamWriter(socket.getOutputStream()), true);

        // Inicializo el protocolo

        Scanner sc = new Scanner(System.in);
        System.out.print("Write a message: ");

        // CLiente envia mensaje al servidor
        out.println(sc.nextLine());

        // Leo mensaje del servidor
        System.out.println(in.readLine());

        // Cierro la conexion
        socket.close();

    }
}

