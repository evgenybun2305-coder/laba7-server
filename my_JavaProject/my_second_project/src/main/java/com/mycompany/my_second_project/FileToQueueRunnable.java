/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

public class FileToQueueRunnable implements Runnable{
    private final String fileName;
    private final BlockingQueue<my_first_interface> queue;

    public FileToQueueRunnable(String fileName, BlockingQueue<my_first_interface> queue) {
        this.fileName = fileName;
        this.queue = queue;
    }


    public void run() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String brand = br.readLine();
            if (brand == null) {
                System.out.println("Файл пуст: " + fileName);
                return;
            }
            brand = brand.trim();

            
            my_first_interface vehicle = new Car(brand, 1);

            
            queue.put(vehicle);
            System.out.println("Добавлено в очередь: " + brand
                    + " (файл: " + fileName + ")");
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла " + fileName + ": " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Поток прерван при добавлении в очередь");
        }
    }
}
