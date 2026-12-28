/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.my_second_project;

import java.io.Serializable;

/**
 *
 * @author Evgeniy
 */
public interface my_first_interface extends Serializable,Cloneable{   

    double getPrice_Model(String model_name_1)
            throws NoSuchModelNameException;

    void setPrice_Model(String model_name_1, double new_price)
            throws NoSuchModelNameException;

    double[] getPrice_massiv();

    String[] getModelNames();

    void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException;

    void addModel(String name, double price)
            throws DuplicateModelNameException;

    void del_Model(String name)
            throws NoSuchModelNameException;

    int get_size_model_massiv();
    String getBrand();
    void setBrand(String brand);
    String Class_name();
    
}
