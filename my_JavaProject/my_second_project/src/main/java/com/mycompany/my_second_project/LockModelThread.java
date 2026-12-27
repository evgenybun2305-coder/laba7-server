/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
public class LockModelThread implements Runnable{
    private final TransportLockSynchronizer sync;
    //в качестве прамаетров транспортное средст и реаэнтр лог  
    public LockModelThread(TransportLockSynchronizer sync1) {
        sync = sync1;
    }

    @Override
    public void run() {
        sync.printAllModels();
    }
    
}
