/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import java.util.ArrayList;
import java.util.List;
public class Quadrocycle implements my_first_interface {
    private String brand;
    private String className = "Quadrocycle";
    private ArrayList<Model> models;

    public static class Model {
        private String name;
        private double price;

        public Model(String name1, double price1) {
            if (!Double.isFinite(price1) || price1 <= 0) {
                throw new ModelPriceOutOfBoundsException(String.valueOf(price1));
            }
            name = name1;
            price = price1;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public void setName(String name1) {
            name = name1;
        }

        public void setPrice(double price1) {
            if (!Double.isFinite(price1) || price1 <= 0) {
                throw new ModelPriceOutOfBoundsException(String.valueOf(price1));
            }
            price = price1;
        }
    }

    public Quadrocycle() {
        brand = "";
        models = new ArrayList<>();
    }

    public Quadrocycle(String brand1, int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер не может быть отрицательным");
        }
        brand = brand1;
        models = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            models.add(new Model("QuadModel" + i, 50.0));
        }
    }

    public Quadrocycle(String brand1) {
        brand = brand1;
        models = new ArrayList<>();
    }

    
    public String getBrand() {
        return brand;
    }

    
    public void setBrand(String brand1) {
        brand = brand1;
    }

    
    public String Class_name() {
        return className;
    }

    private int findModelIndex(String name) {
        for (int i = 0; i < models.size(); i++) {
            if (models.get(i).getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    
    public double getPrice_Model(String model_name) throws NoSuchModelNameException {
        int idx = findModelIndex(model_name);
        if (idx == -1) {
            throw new NoSuchModelNameException("Модель не найдена: " + model_name);
        }
        return models.get(idx).getPrice();
    }

    
    public void setPrice_Model(String model_name, double model_price) throws NoSuchModelNameException {
        if (!Double.isFinite(model_price) || model_price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(model_price));
        }
        int idx = findModelIndex(model_name);
        if (idx == -1) {
            throw new NoSuchModelNameException("Модель не найдена: " + model_name);
        }
        models.get(idx).setPrice(model_price);
    }

    
    public double[] getPrice_massiv() {
        double[] massiv = new double[models.size()];
        for (int i = 0; i < models.size(); i++) {
            massiv[i] = models.get(i).getPrice();
        }
        return massiv;
    }

    
    public String[] getModelNames() {
        String[] massiv = new String[models.size()];
        for (int i = 0; i < models.size(); i++) {
            massiv[i] = models.get(i).getName();
        }
        return massiv;
    }

    
    public void setModelName(String oldName, String newName) throws NoSuchModelNameException, DuplicateModelNameException {
        int oldIdx = findModelIndex(oldName);
        if (oldIdx == -1) {
            throw new NoSuchModelNameException("Модель не найдена: " + oldName);
        }
        int newIdx = findModelIndex(newName);
        if (newIdx != -1 && oldIdx != newIdx) {
            throw new DuplicateModelNameException("Модель уже существует: " + newName);
        }
        models.get(oldIdx).setName(newName);
    }

    
    public void addModel(String name, double price) throws DuplicateModelNameException {
        if (!Double.isFinite(price) || price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(price));
        }
        if (findModelIndex(name) != -1) {
            throw new DuplicateModelNameException("Модель уже существует: " + name);
        }
        models.add(new Model(name, price));
    }

    
    public void del_Model(String name) throws NoSuchModelNameException {
        int index = findModelIndex(name);
        if (index == -1) {
            throw new NoSuchModelNameException("Модель не найдена: " + name);
        }
        models.remove(index);
    }

    
    public int get_size_model_massiv() {
        return models.size();
    }
}