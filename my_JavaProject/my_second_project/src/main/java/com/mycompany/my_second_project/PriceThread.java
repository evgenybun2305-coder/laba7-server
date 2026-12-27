/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
public class PriceThread extends Thread{
    public my_first_interface v;
    public PriceThread(my_first_interface v1) {
        v = v1;
    }
    public void run() {
        double [] array_price = v.getPrice_massiv();
        for(double price : array_price) {
         //   try {
         //       Thread.sleep(20); 
                System.out.println(price);
         //   } catch (InterruptedException e) {
           //     System.out.println("Поток был прерван во время сна");
           // }
            
        }
    }
}
