/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import java.lang.reflect.Constructor;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
public class TransportUtils {

    public static double averagePrice(my_first_interface v1) {
        double[] prices = v1.getPrice_massiv();
        if (prices.length == 0) {
            return 0;
        }
        double sum = 0;
        for (double price : prices) {
            sum += price;
        }
        return sum / prices.length;
    }

    public static void printPriceandName(my_first_interface v2) {
        double[] prices = v2.getPrice_massiv();
        String[] names = v2.getModelNames();
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < prices.length; i++) {
            System.out.print(prices[i] + " ");
        }
        System.out.println();
    }

    public static void outputTransportUtils(my_first_interface v2, OutputStream out)
            throws IOException, NoSuchModelNameException {
        DataOutputStream dataOut = new DataOutputStream(out);

        byte[] class_name = v2.Class_name().getBytes(StandardCharsets.UTF_8);
        dataOut.writeInt(class_name.length);
        dataOut.write(class_name);

        byte[] brand_car_byte = v2.getBrand().getBytes(StandardCharsets.UTF_8);
        dataOut.writeInt(brand_car_byte.length);
        dataOut.write(brand_car_byte);

        int size = v2.get_size_model_massiv();
        dataOut.writeInt(size);

        for (int i = 0; i < size; i++) {
            String name = v2.getModelNames()[i];
            byte[] model_name_byte = name.getBytes(StandardCharsets.UTF_8);
            dataOut.writeInt(model_name_byte.length);
            dataOut.write(model_name_byte);
            double price = v2.getPrice_Model(name);
            dataOut.writeDouble(price);
        }
    }

    public static my_first_interface inputTransportUtils(InputStream in)
            throws DuplicateModelNameException, IOException {
        DataInputStream dataIn = new DataInputStream(in);

        int size_byte2 = dataIn.readInt();
        byte[] class_name = new byte[size_byte2];
        dataIn.readFully(class_name);
        String class_name1 = new String(class_name, StandardCharsets.UTF_8);

        my_first_interface result;
        if ("Car".equals(class_name1)) {
            result = new Car();
        } else if ("Bike".equals(class_name1)) {
            result = new Bike();
        } else if ("Scooter".equals(class_name1)) {
            result = new Scooter();
        } else if ("Quadrocycle".equals(class_name1)) {
            result = new Quadrocycle();
        } else if ("Moped".equals(class_name1)) {
            result = new Moped();
        } else {
            throw new IOException("Неизвестный класс: " + class_name1);
        }

        int size_byte = dataIn.readInt();
        byte[] brand_car_byte = new byte[size_byte];
        dataIn.readFully(brand_car_byte);
        String brand = new String(brand_car_byte, StandardCharsets.UTF_8);
        result.setBrand(brand);

        int size_model_massiv = dataIn.readInt();

        for (int i = 0; i < size_model_massiv; i++) {
            int nameLen = dataIn.readInt();
            byte[] model_name_byte = new byte[nameLen];
            dataIn.readFully(model_name_byte);
            String model_name = new String(model_name_byte, StandardCharsets.UTF_8);
            double price_model = dataIn.readDouble();
            result.addModel(model_name, price_model);
        }

        return result;
    }

    public static void writeTransportUtils(my_first_interface v2, Writer out) {
        PrintWriter dataWt = new PrintWriter(out);

        dataWt.printf("%s%n", v2.Class_name());
        dataWt.printf("%s%n", v2.getBrand());
        dataWt.printf("%d%n", v2.get_size_model_massiv());

        String[] names = v2.getModelNames();
        double[] prices = v2.getPrice_massiv();
        for (int i = 0; i < names.length; i++) {
            dataWt.printf("%s%n", names[i]);
            dataWt.printf("%.2f%n", prices[i]);
        }
        dataWt.flush();
    }

    public static my_first_interface readTransportUtils(Reader in) throws IOException, DuplicateModelNameException 
    { 
        Scanner dataScan = new Scanner(in);
        String class_name1 = dataScan.nextLine().trim();
        my_first_interface result; 
        if ("Car".equals(class_name1)) { result = new Car(); } 
        else if ("Bike".equals(class_name1)) { result = new Bike(); }
        else if ("Scooter".equals(class_name1)) { result = new Scooter(); }
        else if ("Quadrocycle".equals(class_name1)) { result = new Quadrocycle(); } 
        else if ("Moped".equals(class_name1)) { result = new Moped(); }
        else { throw new IOException("Неизвестный класс: " + class_name1); }
        String brand1 = dataScan.nextLine().trim(); result.setBrand(brand1); 
        int size_massiv = Integer.parseInt(dataScan.nextLine().trim());
        
        for (int i = 0; i < size_massiv; i++) {
            String name1 = dataScan.nextLine().trim();
            String priceStr = dataScan.nextLine().trim().replace(',', '.');
            double price = Double.parseDouble(priceStr); result.addModel(name1, price); } return result; }
    public static void outSerialTransportUtils(my_first_interface v2, OutputStream out) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(out);
        oos.writeObject(v2);
        oos.flush();
    }

    public static my_first_interface inSerialTransportUtils(InputStream in) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(in);
        return (my_first_interface) ois.readObject();
    }

    public static my_first_interface createVehicle(String brand, int size, my_first_interface sample) {
        try {
            Class<?> clazz = sample.getClass();
            Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
            Object obj = constructor.newInstance(brand, size);
            return (my_first_interface) obj;
        } catch (Exception e) {
            return null;
        }
    }

    public static double getAveragePrices(my_first_interface... vehicles) {
        double sum = 0;
        int count = 0;
        for (my_first_interface vehicle : vehicles) {
            if (vehicle == null) continue;
            double[] array = vehicle.getPrice_massiv();
            for (double element : array) {
                sum += element;
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }
}