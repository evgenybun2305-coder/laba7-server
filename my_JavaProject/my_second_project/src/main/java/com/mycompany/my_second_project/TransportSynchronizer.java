/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
public class TransportSynchronizer  {
    my_first_interface v;
    Object lock = new Object();
    boolean set = false;
    int current = 0;

    public TransportSynchronizer(my_first_interface v1) {
        v = v1;
    }

    public void printModel() throws InterruptedException {
        synchronized(lock) {
            
            if (!canPrintModel()) { 
                return;
            }             
            while(set) {
                lock.wait();                 
            }
            System.out.println(v.getModelNames()[current]);
            set = true;
            lock.notifyAll();
        }
    } 

    public void printPrice() throws InterruptedException {
        synchronized(lock) {
            if (!canPrintPrice()) {
                return;
            }
            while(!set) {
                lock.wait();   
            }
            System.out.println(v.getPrice_massiv()[current]);
            current++;
            set = false;
            lock.notifyAll();
       }
    }

    public boolean canPrintModel() {
        return current < v.get_size_model_massiv() -1;
    }

    public boolean canPrintPrice() {
        return current < v.get_size_model_massiv() -1; 
    }
}