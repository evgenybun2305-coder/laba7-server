/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class TransportLockSynchronizer {
    private final my_first_interface v;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition modelsDone = lock.newCondition();
    private boolean modelsFinished = false;

    public TransportLockSynchronizer(my_first_interface v1) {
        v = v1;
    }

     public void printAllModels() {
        lock.lock();
        try {
            String[] names = v.getModelNames();
            for (String name : names) {
                System.out.println("Model: " + name);
            }
            modelsFinished = true;
            modelsDone.signalAll(); 
        } finally {
            lock.unlock();
        }
    }

    
    public void printAllPrices() {
        lock.lock();
        try {
            while (!modelsFinished) {
                modelsDone.await(); 
            }
            double[] prices = v.getPrice_massiv();
            for (double price : prices) {
                System.out.println("Price: " + price);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Поток цен был прерван");
        } finally {
            lock.unlock();
        }
    }
    
}
