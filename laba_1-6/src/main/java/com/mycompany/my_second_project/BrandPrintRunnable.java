/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
public class BrandPrintRunnable implements Runnable{
     
    private final my_first_interface v;

    public BrandPrintRunnable(my_first_interface v1) {
        v = v1;
    }

    
    public void run() {
        System.out.println("Марка: " + v.getBrand() + " (поток: " + Thread.currentThread().getName() + ")");
        String [] array = v.getModelNames();
        for(int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}

