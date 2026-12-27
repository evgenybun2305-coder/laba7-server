
package com.mycompany.laba7.matrix;

import java.io.Serializable;
import java.util.Random;

public class Matrix implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int rows;
    private final int cols;
    private final double[][] data;

    public Matrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0)
            throw new IllegalArgumentException("Размеры должны быть положительными");

        if (rows > 100 || cols > 100)
            throw new IllegalArgumentException(
                    "Максимальное количество строк — 100, максимальное количество столбцов — 100");

        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];

        Random rnd = new Random();

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                data[i][j] = Math.round((rnd.nextDouble() * 20 - 10) * 100.0) / 100.0;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public double get(int i, int j) {
        if (i < 0 || i >= rows || j < 0 || j >= cols)
            throw new IndexOutOfBoundsException("Неверный индекс элемента матрицы");

        return data[i][j];
    }

    public void set(int i, int j, double v) {
        if (i < 0 || i >= rows || j < 0 || j >= cols)
            throw new IndexOutOfBoundsException("Неверный индекс элемента матрицы");

        data[i][j] = v;
    }

   public static double sum(Matrix m) {
        double sum = 0;

        for (int i = 0; i < m.rows; i++)
            for (int j = 0; j < m.cols; j++) {
                double v = m.data[i][j];
                double frac = Math.abs(v - (long) v);  
                long cents = Math.round(frac * 100);   
                if (cents % 2 != 0)                     
                    sum += v;
            }

        return Math.round(sum * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (double[] row : data) {
            for (double v : row)
                sb.append(String.format("%8.2f", v));

            sb.append('\n');
        }

        return sb.toString();
    }
}
