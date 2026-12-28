/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
public class NewModelThread implements Runnable {
    TransportSynchronizer v;

    public NewModelThread(TransportSynchronizer v1) {
        v = v1;
    }

    @Override
    public void run() { 
        try {
            while(true) { // кэнт прин
                v.printModel();
                
            }
        } catch (InterruptedException e) {
            
            System.out.println("Поток моделей завершил работу.");
        }
    }
}