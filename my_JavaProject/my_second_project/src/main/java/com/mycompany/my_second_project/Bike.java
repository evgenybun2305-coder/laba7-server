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
public class Bike implements my_first_interface {
    private class Bike_node implements Serializable, Cloneable
    {
        private String model_bike ;
        private double price_bike ;
        private Bike_node next ;
        private Bike_node prev;
        public String get_model_bike() 
        {
           return model_bike;
        }
        public void set_model_bike(String bike_name) 
        {
            model_bike = bike_name;
        }
        public double get_price_bike() 
        {
            return price_bike;
        }
        public void set_model_price(double bike_price) throws ModelPriceOutOfBoundsException
        {
           if (!Double.isFinite(bike_price) || bike_price <= 0) 
           {
               throw new ModelPriceOutOfBoundsException("значение некорректно");
           }
           price_bike = bike_price;
        }
        public Bike_node getNext() 
        {
           return next;   
        }
        public void setNext(Bike_node node) 
        {
            next = node;   
        }
        public Bike_node getPrev() 
        {
            return prev;   
        }
        public void setPrev(Bike_node node) 
        {
            prev = node;   
        }
        public Bike_node(){}
        public Bike_node(String bike_name, double bike_price) throws ModelPriceOutOfBoundsException
        {
           if (!Double.isFinite(bike_price) || bike_price <= 0) 
           {
               throw new ModelPriceOutOfBoundsException("значение некорректно");
           }
           model_bike = bike_name;
           price_bike = bike_price;
        }
    }
    private int size;
    private String brand;
    private Bike_node head;
    private transient long lastModified;
    public String class_name = "Bike";
    public Bike() {
        
        head = new Bike_node();
        head.setNext(head);
        head.setPrev(head);
        lastModified = System.currentTimeMillis();
    }
    public Bike(String brand1,int size1) throws DuplicateModelNameException {// Car construkt
        if (size1 < 0) {
            throw new IllegalArgumentException("Размер не может быть отрицательным");
        }
        brand = brand1;
        head = new Bike_node();
        head.setNext(head);
        head.setPrev(head);
        lastModified = System.currentTimeMillis();
        int count = 1;
        for (int i = 1; i <= size1; i++) {
           String bike_name = "BMV" + count;
           count++;
           addModel(bike_name, 50);
        }
    }
    @Override
    public String toString() 
    {
        StringBuffer bf = new StringBuffer();
        bf.append("Название" + brand + " ");
        bf.append("Количество моделей" + size + " ");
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
        if (obj instanceof Bike) 
        {
            Bike otherBike = (Bike) obj;
            
            if (!this.brand.equals(otherBike.getBrand())) return false; 
            if(this.size != ((Bike) obj).get_size_model_massiv()) 
            {
                return false;
            }
            
            else
            {
               Bike_node p = this.head.next;
               Bike_node n = ((Bike) obj).head.next;
               while(p != this.head ) 
               {
                    if(!p.get_model_bike().equals(n.get_model_bike()) || Double.compare(p.get_price_bike(), n.get_price_bike()) != 0) {
                       return false;
                    }
                    p = p.next;
                    n = n.next;
                }
            }
        }
        else 
        {
            return false;
        }
        return true;
    }
    @Override
    public int hashCode() 
    {
       int result = 1;
       result = 31 * result + (brand == null ? 0 : brand.hashCode());
       result = 31 * result + this.get_size_model_massiv();
       return result;
    }
    @Override
    public Object clone() throws CloneNotSupportedException {
       Bike cloneBike = (Bike) super.clone();
       cloneBike.head = new Bike_node();
       cloneBike.head.next = cloneBike.head;
       cloneBike.head.prev = cloneBike.head;

       Bike_node n = this.head.next;
       while (n != this.head) {
           Bike_node newNode = new Bike_node(n.get_model_bike(), n.get_price_bike());
           newNode.next = cloneBike.head;
           newNode.prev = cloneBike.head.prev;
           cloneBike.head.prev.next = newNode;
           cloneBike.head.prev = newNode;
        
           n = n.next;
       }
       return cloneBike;
    }
    public String Class_name() {
        return class_name;
    }
    public Bike_node find(String name) {
        Bike_node current = head.getNext();
        while (current != head) {
            if (current.get_model_bike().equals(name)) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }
    public void addModel(String name, double price) throws DuplicateModelNameException
        {
              if (!Double.isFinite(price) || price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(price));
        }

        if(findModelName(name)) 
        {
            throw new DuplicateModelNameException("модель с данным именем существует");
        } 
      

        Bike_node newnode = new Bike_node(name, price);
        Bike_node tail = head.getPrev();

        newnode.setNext(head);
        newnode.setPrev(tail);
        tail.setNext(newnode);
        head.setPrev(newnode);

        size++;
        lastModified = System.currentTimeMillis();
    }
    public double getPrice_Model(String name) throws NoSuchModelNameException {
        Bike_node found = find(name);
        if (found == null) {
            throw new NoSuchModelNameException(name);
        }
        return found.get_price_bike();
    }
    public void setPrice_Model(String name, double price)
            throws NoSuchModelNameException {

        if (!Double.isFinite(price) || price <= 0) {
            throw new ModelPriceOutOfBoundsException(String.valueOf(price));
        }

        Bike_node found = find(name);
        if (found == null) {
            throw new NoSuchModelNameException(name);
        }
        found.set_model_price(price);
        lastModified = System.currentTimeMillis();
    }
    public double[] getPrice_massiv() {
        double[] result = new double[size];
        Bike_node current = head.getNext();
        int i = 0;
        while (current != head) {
            result[i++] = current.get_price_bike();
            current = current.getNext();
        }
        return result;
    }
    public String[] getModelNames() {
        String[] result = new String[size];
        Bike_node current = head.getNext();
        int i = 0;
        while (current != head) {
            result[i++] = current.get_model_bike();
            current = current.getNext();
        }
        return result;
    }

    public void del_Model(String name) throws NoSuchModelNameException {
        Bike_node found = find(name);
        if (found == null) {
            throw new NoSuchModelNameException(name);
        }
        found.getPrev().setNext(found.getNext());
        found.getNext().setPrev(found.getPrev());
        found.setPrev(null);
        found.setNext(null);
        size--;
        lastModified = System.currentTimeMillis();
    }
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {
        Bike_node p = head.getNext();
        String fullname;
        
        Bike_node f = null;
        if(head != null && head.getNext() != head) 
        {
            while(p != head ) 
            {
                fullname = p.get_model_bike();
                if(p.get_model_bike().equals(oldName)) 
                
                    f = p;
                    if(fullname.equals(newName)) 
                    {
                       throw new DuplicateModelNameException(newName);
                    }
                   
                p = p.getNext();   
            }
            if(f == null) 
            {
                throw new NoSuchModelNameException(oldName);
            }
                         f.set_model_bike(newName);
            
        }
    } 

    public boolean findModelName(String name) 
    {
        Bike_node p = head.getNext();
        boolean name1 = false;
        if(head != null && head.getNext() != head) 
        {
            while(p != head && name1 != true) 
            {
                if(p.get_model_bike().equals(name)) 
                {
                    name1 = true;
                }
                p = p.getNext();
            }
        }
        return name1;
    }
    public int get_size_model_massiv() {
        return size;
    }
    public long getLastModified() {
        return lastModified;
    }
    public String getBrand() {
       return brand;
    }

    public void setBrand(String brand1) {
       brand = brand1;
    }
}
