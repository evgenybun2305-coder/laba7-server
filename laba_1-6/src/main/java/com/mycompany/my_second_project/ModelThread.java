/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
public class ModelThread extends Thread{
    public my_first_interface v;
    public ModelThread(my_first_interface v1) {
        v = v1;
    }
    
    public void run(){ 
        String [] name_array = v.getModelNames();
        for (int i = 0; i < name_array.length; i++) {
           // try {
            //    Thread.sleep(20); 
                String name = name_array[i];
                System.out.println(name);
          //  } catch (InterruptedException e) {
          //      System.out.println("Поток был прерван во время сна"); 
          //  }
             
        }
    }  
}
