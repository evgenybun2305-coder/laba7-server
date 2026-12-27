
package com.mycompany.laba7.client;

import com.mycompany.laba7.matrix.Matrix;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.Socket;

public class MatrixClientApp extends JFrame {

    private final JTextField rowsField = new JTextField(5);
    private final JTextField colsField = new JTextField(5);
    private final JTextField portField = new JTextField("12345", 6);

    private final JTextField rowField = new JTextField(5);
    private final JTextField colField = new JTextField(5);
    private final JTextField valueField = new JTextField(7);

    private final JTextArea output = new JTextArea(18, 45);

    private Matrix matrix;

    public MatrixClientApp() {
        super("Клиент — Матрица (Задание 1)");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        Color pink = new Color(255, 182, 193);
        getContentPane().setBackground(pink);

        JPanel top = new JPanel(new FlowLayout());
        top.setBackground(pink);

        top.add(new JLabel("Строки (до 100):"));
        top.add(rowsField);

        top.add(new JLabel("Столбцы (до 100):"));
        top.add(colsField);

        top.add(new JLabel("Порт:"));
        top.add(portField);

        JButton createBtn = new JButton("Создать матрицу");
        createBtn.addActionListener(e -> createMatrix());

        top.add(createBtn);

        JPanel editPanel = new JPanel(new FlowLayout());
        editPanel.setBackground(pink);

        editPanel.add(new JLabel("Строка:"));
        editPanel.add(rowField);

        editPanel.add(new JLabel("Столбец:"));
        editPanel.add(colField);

        editPanel.add(new JLabel("Новое значение:"));
        editPanel.add(valueField);

        JButton editBtn = new JButton("Изменить элемент");
        editBtn.addActionListener(e -> editElement());

        editPanel.add(editBtn);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.setBackground(pink);
        northPanel.add(top, BorderLayout.NORTH);
        northPanel.add(editPanel, BorderLayout.SOUTH);

        output.setEditable(false);
        output.setBackground(new Color(255, 228, 235));
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JButton sendBtn = new JButton("Отправить матрицу серверу");
        sendBtn.setBackground(pink);
        sendBtn.setOpaque(true);
        sendBtn.setBorderPainted(false);
        sendBtn.setFocusPainted(false);

        sendBtn.addActionListener(e -> onSend());

        add(northPanel, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
        add(sendBtn, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private int parsePositiveInt(String s, String name) {
        if (s == null || s.trim().isEmpty())
            throw new IllegalArgumentException(name + ": поле пустое");

        try {
            int v = Integer.parseInt(s.trim());

            if (v <= 0)
                throw new IllegalArgumentException(name + ": должно быть положительным числом");

            return v;

        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(name + ": введите целое положительное число");
        }
    }

    private void createMatrix() {
        try {
            int rows = parsePositiveInt(rowsField.getText(), "Строки");
            int cols = parsePositiveInt(colsField.getText(), "Столбцы");

            matrix = new Matrix(rows, cols);

            output.setText("Исходная матрица:\n");
            output.append(matrix.toString());

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Ошибка ввода",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editElement() {
        if (matrix == null) {
            JOptionPane.showMessageDialog(this,
                    "Сначала создайте матрицу",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int row = parsePositiveInt(rowField.getText(), "Строка");
            int col = parsePositiveInt(colField.getText(), "Столбец");

            if (row > matrix.getRows() || col > matrix.getCols())
                throw new IllegalArgumentException("Элемент с такими координатами не существует");

            String s = valueField.getText().trim().replace(',', '.');

            if (s.isEmpty())
                throw new IllegalArgumentException("Введите новое значение");

            double value;

            try {
                value = Double.parseDouble(s);
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Введите вещественное число");
            }

            if (Double.isNaN(value) || Double.isInfinite(value))
                throw new IllegalArgumentException("Введите конечное вещественное число");

            matrix.set(row - 1, col - 1, value);

            output.setText("Матрица после изменения элемента:\n");
            output.append(matrix.toString());

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Ошибка ввода",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSend() {
        if (matrix == null) {
            JOptionPane.showMessageDialog(this,
                    "Сначала создайте матрицу",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int port;

        try {
            port = parsePositiveInt(portField.getText(), "Порт");

            if (port > 65535)
                throw new IllegalArgumentException("Порт не должен превышать 65535");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Ошибка ввода",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String host = "localhost";

        try {
           
            try (Socket socket = new Socket(host, port);
                 ObjectOutputStream out =
                         new ObjectOutputStream(socket.getOutputStream());
                 ObjectInputStream in =
                         new ObjectInputStream(socket.getInputStream())) {

                out.writeObject(matrix);
                out.flush();

                double result = in.readDouble();

                

                output.append("\nСумма нечётных элементов: " + result + "\n");
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ошибка соединения: " + ex.getMessage(),
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new MatrixClientApp().setVisible(true));
    }
}
