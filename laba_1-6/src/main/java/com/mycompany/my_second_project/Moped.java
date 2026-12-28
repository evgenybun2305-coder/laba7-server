/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import com.mycompany.my_second_project.Quadrocycle.Model;
import java.util.LinkedList;
import java.util.List;
public class Moped implements my_first_interface {
    private String brand;
    private String class_name = "Moped";
    private LinkedList<Model> models;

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

    public Moped() {
        brand = "";
        models = new LinkedList<>();
    }

    public Moped(String brand1, int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер не может быть отрицательным");
        }
        brand = brand1;
        models = new LinkedList<>();
        for (int i = 1; i <= size; i++) {
            models.add(new Model("MopedModel" + i, 50.0));
        }
    }

    public Moped(String brand1) {
        brand = brand1;
        models = new LinkedList<>();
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

    private Model findModel(String name) {
        for (Model model : models) {
            if (model.getName().equals(name)) {
                return model;
            }
        }
        return null;
    }

    
    public double getPrice_Model(String model_name_1) throws NoSuchModelNameException {
        Model model = findModel(model_name_1);
        if (model == null) {
            throw new NoSuchModelNameException("Модель не найдена: " + model_name_1);
        }
        return model.getPrice();
    }

    
    public void setPrice_Model(String model_name_1, double new_price) throws NoSuchModelNameException {
        if (!Double.isFinite(new_price) || new_price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(new_price));
        }
        Model model = findModel(model_name_1);
        if (model == null) {
            throw new NoSuchModelNameException("Модель не найдена: " + model_name_1);
        }
        model.setPrice(new_price);
    }

    
    public double[] getPrice_massiv() {
        double[] array = new double[models.size()];
        int index = 0;
        for (Model model : models) {
            array[index++] = model.getPrice();
        }
        return array;
    }

    
    public String[] getModelNames() {
        String[] array = new String[models.size()];
        int index = 0;
        for (Model model : models) {
            array[index++] = model.getName();
        }
        return array;
    }

    
    public void setModelName(String oldName, String newName) throws NoSuchModelNameException, DuplicateModelNameException {
        Model model = findModel(oldName);
        if (model == null) {
            throw new NoSuchModelNameException("Модель не найдена: " + oldName);
        }
        if (findModel(newName) != null && !oldName.equals(newName)) {
            throw new DuplicateModelNameException("Модель с таким именем уже существует: " + newName);
        }
        model.setName(newName);
    }

    
    public void addModel(String name, double price) throws DuplicateModelNameException {
        if (!Double.isFinite(price) || price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(price));
        }
        if (findModel(name) != null) {
            throw new DuplicateModelNameException("Модель с таким именем уже существует: " + name);
        }
        models.add(new Model(name, price));
    }

    
    public void del_Model(String name) throws NoSuchModelNameException {
        Model model = findModel(name);
        if (model == null) {
            throw new NoSuchModelNameException("Модель не найдена: " + name);
        }
        models.remove(model);
    }

    
    public int get_size_model_massiv() {
        return models.size();
    }
}