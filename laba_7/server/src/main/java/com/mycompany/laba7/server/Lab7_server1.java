
package com.mycompany.laba7.server;

import com.mycompany.laba7.matrix.Matrix;
import java.io.*;
import java.net.*;
// taskkill /F /IM java.exe
public class Lab7_server1 {

    public static final int PORT = 8085;

    public static void main(String[] args) throws IOException {

        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        try (ServerSocket server = new ServerSocket(PORT)) {

            System.out.println("Последовательный сервер запущен на порту " + PORT);

            while (true) {

                try (Socket client = server.accept();
                     ObjectInputStream in =
                             new ObjectInputStream(client.getInputStream());
                     ObjectOutputStream out =
                             new ObjectOutputStream(client.getOutputStream())) {

                    Matrix m = (Matrix) in.readObject();

                    double res = Matrix.sum(m);

                    out.writeDouble(res);
                    out.flush();

                } catch (ClassNotFoundException e) {
                    System.err.println("Класс не найден: " + e.getMessage());
                }
            }
        }
    }
}
