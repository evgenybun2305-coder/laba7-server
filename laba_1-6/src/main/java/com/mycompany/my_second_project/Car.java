/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import java.io.Serializable;
import java.util.Arrays;
public class Car implements my_first_interface {

    public class Model implements Serializable ,Cloneable
    {
            private String model_name;
            private double price;
            public String getModel_name()
            {
               return model_name;
            }
            public void setPrice(double price_1)
            {
               if(price_1 <= 0 || Double.isNaN(price_1)) 
               {
                   throw new ModelPriceOutOfBoundsException(String.valueOf(price_1));
               }
               price = price_1;
            }
            public void setModel_name(String model_name1)
            {
               model_name = model_name1;
            }
            public double getPrice()
            {
               return price;
            }
            public Model(String Model_name, double Price_1) 
            {
               if(Price_1 <= 0 || Double.isNaN(Price_1)) 
               {
                  throw new ModelPriceOutOfBoundsException(String.valueOf(Price_1));
               }
               model_name = Model_name;
               price = Price_1;
            }
    }
    private String brand;
    private Model[] model_massiv;
    public String class_name = "Car";

    public Car(String brand1, int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер массива не может быть отрицательным: " + size);
        }
        brand = brand1;
        model_massiv = new Model[size];
        for (int i = 0; i < size; i++) {
            model_massiv[i] = new Model("BMV" + (i + 1), 50);
        }
    }
    public Car() {
       brand = "";
       model_massiv = new Model[0];
    }
    
    @Override
    public String toString() 
    {
        StringBuffer bf = new StringBuffer();
        bf.append("Название" + brand + " ");
        bf.append("Количество моделей" + model_massiv.length + " ");
        String avto = bf.toString();
        return avto;
    }
    
    @Override 
    public boolean equals(Object obj) 
    {
        if (obj == null) {
           return false;
        }
          if (obj == this) {
            return true;
            }

        if (obj instanceof Car) 
        {
          
        
            Car otherCar = (Car) obj; 
    
            if(this.model_massiv.length != otherCar.get_size_model_massiv()) {
               return false;
            }
            if (!this.brand.equals(otherCar.getBrand())) return false;
            for(int i = 0; i < this.model_massiv.length; i++) 
            {
               boolean nameIsEqual = this.model_massiv[i].getModel_name().equals(otherCar.model_massiv[i].getModel_name());
               boolean priceIsEqual = (Double.compare(this.model_massiv[i].getPrice(), otherCar.model_massiv[i].getPrice()) == 0);

               if (!nameIsEqual || !priceIsEqual) 
               {
                   return false;
               }
            }
        
            return true;
        } 
        else 
        {
           return false; 
        }
    }
    @Override
    public int hashCode() {
       int result = 1;
       result = 31 * result + (brand == null ? 0: brand.hashCode());
       result = 31 * result + (model_massiv == null ? 0: java.util.Arrays.hashCode(model_massiv));
       return result;
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException {
       Car cloneCar = (Car) super.clone();
       cloneCar.model_massiv = new Model[cloneCar.get_size_model_massiv()];
       for(int i = 0; i < cloneCar.get_size_model_massiv(); i++) 
       {
           cloneCar.model_massiv[i] = new Model(this.model_massiv[i].getModel_name(), this.model_massiv[i].getPrice());
       }
       return cloneCar;
    }
    
    public String Class_name() {
        return class_name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    

    public int findModelIndex(String name) {
        for (int i = 0; i < model_massiv.length; i++) {
            if (model_massiv[i].getModel_name().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    public boolean find_model_name(String name) {
        return findModelIndex(name) != -1;
    }

    

    public double getPrice_Model(String model_name_1) throws NoSuchModelNameException {
        int idx = findModelIndex(model_name_1);
        if (idx == -1) {
            throw new NoSuchModelNameException("Модель не найдена: " + model_name_1);
        }
        return model_massiv[idx].getPrice();
    }

    public void setPrice_Model(String model_name_1, double new_price) throws NoSuchModelNameException { 
        boolean flag = false;
        for (int i = 0; i < model_massiv.length; i++) {
           if (model_name_1.equals(model_massiv[i].getModel_name())) {
               model_massiv[i].setPrice(new_price);
               flag = true;
               break;
            }
        }
        if(flag == false) 
        {
            throw new NoSuchModelNameException(
              "Модель не найдена: " + model_name_1);
            }
        }
        


    public double[] getPrice_massiv() {
        double[] price_massiv = new double[model_massiv.length];
        for (int i = 0; i < model_massiv.length; i++) {
            price_massiv[i] = model_massiv[i].getPrice();
        }
        return price_massiv;
    }
    public String[] getModelNames() {
        String[] names = new String[model_massiv.length];
        for (int i = 0; i < model_massiv.length; i++) {
            names[i] = model_massiv[i].getModel_name();
        }
        return names;
    }
    public void setModelName(String oldName, String newName)
        throws NoSuchModelNameException, DuplicateModelNameException {
        int oldIdx = -1;
        int newIdx = -1;
        for (int i = 0; i < model_massiv.length; i++) {
           String name = model_massiv[i].getModel_name();
           if (name.equals(oldName)) {
              oldIdx = i;
            }
           if (name.equals(newName)) {
              newIdx = i;
            }
           if (oldIdx != -1 && (newIdx != -1 || oldName.equals(newName))) {
              break;
            }
        }
        if (oldIdx == -1) {
           throw new NoSuchModelNameException("Модель не найдена: " + oldName);
        }
    
        if (newIdx != -1) {
           throw new DuplicateModelNameException("Модель уже существует: " + newName);
        }
        model_massiv[oldIdx].setModel_name(newName);
    }


    public void addModel(String new_name, double new_price)
        throws DuplicateModelNameException {
        if (new_price > 0 && !Double.isNaN(new_price) && !Double.isInfinite(new_price)) {
            if (find_model_name(new_name)) {
               throw new DuplicateModelNameException("Модель уже существует: " + new_name);
            }
            model_massiv = Arrays.copyOf(model_massiv, model_massiv.length + 1);
            model_massiv[model_massiv.length - 1] = new Model(new_name, new_price);
        }
    }

    

    public void del_Model(String del_name) throws NoSuchModelNameException {
        int pos = findModelIndex(del_name);
        if (pos == -1) {
            throw new NoSuchModelNameException("Модель не найдена: " + del_name);
        }
        System.arraycopy(model_massiv, pos + 1, model_massiv, pos,model_massiv.length - pos - 1);
        model_massiv = Arrays.copyOf(model_massiv, model_massiv.length - 1);
    }


    public int get_size_model_massiv() {
        return model_massiv.length;
    }
    public Model[] get_Model_massiv() {
        return model_massiv;
    }
}
