
package com.mycompany.laba7.server;

import com.mycompany.laba7.matrix.Matrix;
import java.io.*;
import java.net.*;

public class Lab7_server2 {

    public static final int PORT = 8092;

    public static void main(String[] args) throws IOException {

        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        try (ServerSocket server = new ServerSocket(PORT)) {

            System.out.println("Параллельный сервер запущен на порту " + PORT);

            while (true) {

                Socket client = server.accept();

                new Thread(() -> handle(client)).start();
            }
        }
    }

    private static void handle(Socket client) {

        try (Socket s = client;
             ObjectInputStream in =
                     new ObjectInputStream(s.getInputStream());
             ObjectOutputStream out =
                     new ObjectOutputStream(s.getOutputStream())) {

            Matrix m = (Matrix) in.readObject();

            double res = Matrix.sum(m);

           
            out.writeDouble(res);
            out.flush();

        } catch (Exception e) {
            System.err.println("Ошибка обработки: " + e.getMessage());
        }
    }
}
