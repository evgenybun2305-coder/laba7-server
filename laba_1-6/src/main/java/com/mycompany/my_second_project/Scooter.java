/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;
import java.util.Set;
public class Scooter implements my_first_interface {
    private String brand;
    private String class_name = "Scooter";
    private Map<String, Double> models;

    public Scooter() {
        brand = "";
        models = new HashMap<>();
    }

    public Scooter(String brand1, int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер не может быть отрицательным");
        }
        brand = brand1;
        models = new HashMap<>();
        for (int i = 1; i <= size; i++) {
            models.put("ScooterModel" + i, 50.0);
        }
    }

    public Scooter(String brand1) {
        brand = brand1;
        models = new HashMap<>();
    }

    
    public String getBrand() {
        return brand;
    }

    
    public void setBrand(String brand1) {
        brand = brand1;
    }

    
    public String Class_name() {
        return class_name;
    }

    
    public double getPrice_Model(String name) throws NoSuchModelNameException {
        if (models.containsKey(name)) {
            return models.get(name);
        }
        throw new NoSuchModelNameException("Модель " + name + " не найдена");
    }

    
    public void setPrice_Model(String name, double price) throws NoSuchModelNameException {
        if (!Double.isFinite(price) || price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(price));
        }
        if (!models.containsKey(name)) {
            throw new NoSuchModelNameException("Модель " + name + " не найдена");
        }
        models.put(name, price);
    }

    
    public double[] getPrice_massiv() {
        double[] array = new double[models.size()];
        int index = 0;
        for (Double price : models.values()) {
            array[index++] = price;
        }
        return array;
    }

    
    public String[] getModelNames() {
        String[] array = new String[models.size()];
        int index = 0;
        for (String name : models.keySet()) {
            array[index++] = name;
        }
        return array;
    }

    
    public void setModelName(String oldName, String newName) throws NoSuchModelNameException, DuplicateModelNameException {
        if (!models.containsKey(oldName)) {
            throw new NoSuchModelNameException("Модель " + oldName + " не найдена");
        }
        if (models.containsKey(newName) && !oldName.equals(newName)) {
            throw new DuplicateModelNameException("Модель " + newName + " уже существует");
        }
        Double value = models.remove(oldName);
        models.put(newName, value);
    }

    
    public void addModel(String name, double price) throws DuplicateModelNameException {
        if (!Double.isFinite(price) || price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(price));
        }
        if (models.containsKey(name)) {
            throw new DuplicateModelNameException("Модель " + name + " уже существует");
        }
        models.put(name, price);
    }

    
    public void del_Model(String name) throws NoSuchModelNameException {
        if (!models.containsKey(name)) {
            throw new NoSuchModelNameException("Модель " + name + " не найдена");
        }
        models.remove(name);
    }

    
    public int get_size_model_massiv() {
        return models.size();
    }
}