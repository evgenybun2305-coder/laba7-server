/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.my_second_project;

/**
 *
 * @author Evgeniy
 */
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.net.ServerSocket;
import java.net.Socket; 
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class My_second_project {

    public static void createBrandFiles() {
    String[] brands = {"BMW", "Audi", "Lada", "Toyota", "Honda"};
    for (int i = 0; i < brands.length; i++) {
        String fileName = "brand" + (i + 1) + ".txt";
        java.io.File file = new java.io.File(fileName);
        try (java.io.FileWriter fw = new java.io.FileWriter(file)) {
            fw.write(brands[i]);
        } catch (java.io.IOException e) {
            System.out.println("Не удалось создать файл " + fileName + ": " + e.getMessage());
        }
    }
    System.out.println("Файлы brand1.txt … brand5.txt созданы в: "
            + System.getProperty("user.dir"));
}
    public static void main(String[] args) {
        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {
            e.printStackTrace();
        }
//
//        System.out.println("========================================");
//        System.out.println("===== Лабораторная работа номер 5 ======");
//        System.out.println("========================================");
//
//        System.out.println("\n===== Задание 1: Рефлексия =====");
//        try {
//    
//    if (args.length < 4) {
//        System.out.println("Недостаточно аргументов!");
//        System.out.println("Использование: java My_second_project <полный_класс> <метод> <имя_модели> <цена>");
//        System.out.println("Пример: java My_second_project com.mycompany.my_second_project.Car setPrice_Model BMV1 999.99");
//        return;
//    }
//
//    String className = args[0];         
//    String methodName = args[1];         
//    String modelName = args[2];          
//    double newPrice = Double.parseDouble(args[3]); 
//
//    
//    if (!className.contains(".")) {
//        className = "com.mycompany.my_second_project." + className;
//    }
//
//    Class<?> clazz = Class.forName(className);
//
//    
//    Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
//    Object carObj = constructor.newInstance("Lada", 3);
//
//    
//    Method method = clazz.getMethod(methodName, String.class, double.class);
//    method.invoke(carObj, modelName, newPrice);
//
//    
//    my_first_interface vehicle = (my_first_interface) carObj;
//    System.out.println("Марка: " + vehicle.getBrand());
//    System.out.println("Количество моделей: " + vehicle.get_size_model_massiv());
//
//    String[] names = vehicle.getModelNames();
//    double[] prices = vehicle.getPrice_massiv();
//    for (int i = 0; i < names.length; i++) {
//        System.out.println(names[i] + " -> " + prices[i]);
//    }
//
//} catch (ClassNotFoundException e) {
//    System.out.println("Класс не найден: " + e.getMessage());
//} catch (NoSuchMethodException e) {
//    System.out.println("Метод или конструктор не найден: " + e.getMessage());
//} catch (Exception e) {
//    System.out.println("Ошибка задания 1: " + e.getMessage());
//    e.printStackTrace();
//}
//        System.out.println("\n===== Задание 2: createVehicle =====");
//        try {
//            my_first_interface sampleCar = new Car("BMW", 4);
//            my_first_interface created = TransportUtils.createVehicle("Lada-Granta", 5, sampleCar);
//            if (created != null) {
//                System.out.println("Создан объект класса: " + created.Class_name());
//                System.out.println("Марка: " + created.getBrand());
//                System.out.println("Размер: " + created.get_size_model_massiv());
//                System.out.println("Модели: " + Arrays.toString(created.getModelNames()));
//                System.out.println("Цены: " + Arrays.toString(created.getPrice_massiv()));
//            } else {
//                System.out.println("createVehicle вернул null");
//            }
//
//            my_first_interface sampleBike = new Bike("Yamaha", 3);
//            my_first_interface createdBike = TransportUtils.createVehicle("Honda", 4, sampleBike);
//            if (createdBike != null) {
//                System.out.println("Создан Bike: " + createdBike.getBrand() + ", размер: " + createdBike.get_size_model_massiv());
//            }
//        } catch (Exception e) {
//            System.out.println("Ошибка задания 2: " + e.getMessage());
//        }
//
//        System.out.println("\n===== Задание 3: Scooter (HashMap) =====");
//        try {
//            Scooter scooter = new Scooter("Xiaomi", 3);
//            System.out.println("Класс: " + scooter.Class_name());
//            System.out.println("Марка: " + scooter.getBrand());
//            System.out.println("Размер: " + scooter.get_size_model_massiv());
//            System.out.println("Модели: " + Arrays.toString(scooter.getModelNames()));
//            System.out.println("Цены: " + Arrays.toString(scooter.getPrice_massiv()));
//
//            scooter.addModel("Pro", 350.0);
//            System.out.println("После addModel Pro: " + Arrays.toString(scooter.getModelNames()));
//            System.out.println("Цена Pro: " + scooter.getPrice_Model("Pro"));
//
//            scooter.setPrice_Model("ScooterModel1", 120.5);
//            System.out.println("После setPrice ScooterModel1: " + scooter.getPrice_Model("ScooterModel1"));
//
//            scooter.setModelName("ScooterModel2", "Max");
//            System.out.println("После setModelName: " + Arrays.toString(scooter.getModelNames()));
//
//            scooter.del_Model("ScooterModel3");
//            System.out.println("После del_Model: размер = " + scooter.get_size_model_massiv());
//            System.out.println("Модели: " + Arrays.toString(scooter.getModelNames()));
//
//            scooter.setBrand("Ninebot");
//            System.out.println("Новая марка: " + scooter.getBrand());
//        } catch (Exception e) {
//            System.out.println("Ошибка Scooter: " + e.getMessage());
//        }
//
//        System.out.println("\n===== Задание 4: Quadrocycle (ArrayList) =====");
//        try {
//            Quadrocycle quad = new Quadrocycle("Can-Am", 3);
//            System.out.println("Класс: " + quad.Class_name());
//            System.out.println("Марка: " + quad.getBrand());
//            System.out.println("Размер: " + quad.get_size_model_massiv());
//            System.out.println("Модели: " + Arrays.toString(quad.getModelNames()));
//            System.out.println("Цены: " + Arrays.toString(quad.getPrice_massiv()));
//
//            quad.addModel("Outlander", 45000.0);
//            System.out.println("После addModel: " + Arrays.toString(quad.getModelNames()));
//            System.out.println("Цена Outlander: " + quad.getPrice_Model("Outlander"));
//
//            quad.setPrice_Model("QuadModel1", 38000.0);
//            System.out.println("После setPrice QuadModel1: " + quad.getPrice_Model("QuadModel1"));
//
//            quad.setModelName("QuadModel2", "Renegade");
//            System.out.println("После setModelName: " + Arrays.toString(quad.getModelNames()));
//
//            quad.del_Model("QuadModel3");
//            System.out.println("После del_Model: размер = " + quad.get_size_model_massiv());
//            System.out.println("Модели: " + Arrays.toString(quad.getModelNames()));
//
//            quad.setBrand("Polaris");
//            System.out.println("Новая марка: " + quad.getBrand());
//        } catch (Exception e) {
//            System.out.println("Ошибка Quadrocycle: " + e.getMessage());
//        }
//
//        System.out.println("\n===== Задание 5: Moped (LinkedList) =====");
//        try {
//            Moped moped = new Moped("Honda", 3);
//            System.out.println("Класс: " + moped.Class_name());
//            System.out.println("Марка: " + moped.getBrand());
//            System.out.println("Размер: " + moped.get_size_model_massiv());
//            System.out.println("Модели: " + Arrays.toString(moped.getModelNames()));
//            System.out.println("Цены: " + Arrays.toString(moped.getPrice_massiv()));
//
//            moped.addModel("Dio", 850.0);
//            System.out.println("После addModel: " + Arrays.toString(moped.getModelNames()));
//            System.out.println("Цена Dio: " + moped.getPrice_Model("Dio"));
//
//            moped.setPrice_Model("MopedModel1", 720.0);
//            System.out.println("После setPrice MopedModel1: " + moped.getPrice_Model("MopedModel1"));
//
//            moped.setModelName("MopedModel2", "Lead");
//            System.out.println("После setModelName: " + Arrays.toString(moped.getModelNames()));
//
//            moped.del_Model("MopedModel3");
//            System.out.println("После del_Model: размер = " + moped.get_size_model_massiv());
//            System.out.println("Модели: " + Arrays.toString(moped.getModelNames()));
//
//            moped.setBrand("Yamaha");
//            System.out.println("Новая марка: " + moped.getBrand());
//        } catch (Exception e) {
//            System.out.println("Ошибка Moped: " + e.getMessage());
//        }
//
//        System.out.println("\n===== Задание 6: getAveragePrices (varargs) =====");
//        try {
//            my_first_interface car = new Car("Toyota", 3);
//            my_first_interface bike = new Bike("Suzuki", 2);
//            my_first_interface scooter = new Scooter("Segway", 2);
//            my_first_interface quad = new Quadrocycle("BRP", 2);
//            my_first_interface moped = new Moped("Vespa", 2);
//
//            double avg = TransportUtils.getAveragePrices(car, bike, scooter, quad, moped);
//            System.out.println("Средняя цена всех моделей: " + avg);
//
//            double avg2 = TransportUtils.getAveragePrices(car, bike);
//            System.out.println("Средняя цена Car + Bike: " + avg2);
//
//            double avg3 = TransportUtils.getAveragePrices(scooter);
//            System.out.println("Средняя цена только Scooter: " + avg3);
//        } catch (Exception e) {
//            System.out.println("Ошибка задания 6: " + e.getMessage());
//        }
//
//        System.out.println("\n===== Задание 7: printf + Scanner =====");
//        try {
//            my_first_interface testVehicle = new Scooter("TestBrand", 2);
//            testVehicle.addModel("Extra", 200.0);
//
//            java.io.StringWriter sw = new java.io.StringWriter();
//            TransportUtils.writeTransportUtils(testVehicle, sw);
//            String written = sw.toString();
//            System.out.println("Записано через printf:");
//            System.out.println(written);
//
//            java.io.StringReader sr = new java.io.StringReader(written);
//            my_first_interface readVehicle = TransportUtils.readTransportUtils(sr);
//            System.out.println("Прочитано через Scanner:");
//            System.out.println("Класс: " + readVehicle.Class_name());
//            System.out.println("Марка: " + readVehicle.getBrand());
//            System.out.println("Размер: " + readVehicle.get_size_model_massiv());
//            System.out.println("Модели: " + Arrays.toString(readVehicle.getModelNames()));
//            System.out.println("Цены: " + Arrays.toString(readVehicle.getPrice_massiv()));
//        } catch (Exception e) {
//            System.out.println("Ошибка задания 7: " + e.getMessage());
//            e.printStackTrace();
//        }
        System.out.println("========================================");
        System.out.println("===== Лабораторная работа номер 6 ======");
        System.out.println("========================================"); 
        System.out.println("Задание1");
        
        my_first_interface car1 = new Car("BMV", 600);
        
        ModelThread first_thread = new ModelThread(car1);
        PriceThread second_thread = new PriceThread(car1);
        
        first_thread.setPriority(Thread.MAX_PRIORITY);
        second_thread.setPriority(Thread.MIN_PRIORITY);
        
        
//        first_thread.setPriority(10);
//        second_thread.setPriority(1);
        first_thread.start();
        second_thread.start();
        
        System.out.println("Задание2");
        
        my_first_interface car2 = new Car("BMV", 6);
        TransportSynchronizer Syns = new TransportSynchronizer(car2);
        
        NewModelThread task1 = new NewModelThread(Syns);
        NewPriceThread task2 = new NewPriceThread(Syns);
        
        Thread flow1 = new Thread(task1);
        Thread flow2 = new Thread(task2);
        
        flow1.start();
        flow2.start();
//        System.out.println("\n========================================");
//        System.out.println("Задание 3");
//        System.out.println("========================================");
//
//        my_first_interface car3 = new Car("BMV", 6);
//        TransportLockSynchronizer lockSync = new TransportLockSynchronizer(car3);
//        LockModelThread lockModelTask = new LockModelThread(lockSync);
//        LockPriceThread lockPriceTask = new LockPriceThread(lockSync);
//        
//        Thread lockModelFlow = new Thread(lockModelTask);
//        Thread lockPriceFlow = new Thread(lockPriceTask);
//        
//        lockModelFlow.start();
//        lockPriceFlow.start();
//
//        try {
//            lockModelFlow.join();
//            lockPriceFlow.join();
//            
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//        System.out.println("\n========================================");
//        System.out.println("Задание 4");
//        System.out.println("========================================");
//
//        my_first_interface car4a = new Car("BMW", 3);
//        my_first_interface car4b = new Car("Audi", 2);
//        my_first_interface car4c = new Car("Lada", 4);
//        my_first_interface car4d = new Car("Toyota", 1);
//
//        ExecutorService executor = Executors.newFixedThreadPool(2);
//        executor.execute(new BrandPrintRunnable(car4a));
//        executor.execute(new BrandPrintRunnable(car4b));
//        executor.execute(new BrandPrintRunnable(car4c));
//        executor.execute(new BrandPrintRunnable(car4d));
//        executor.shutdown();
//
//        while (!executor.isTerminated()) {
//            try {
//                Thread.sleep(50);
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//                break;
//            }
//        }

//        
    
//        System.out.println("\n========================================");
//        System.out.println("Задание 5");
//        System.out.println("========================================");
//        
//        createBrandFiles();
//        int queueCapacity = 2;
//        ArrayBlockingQueue<my_first_interface> queue =
//                new ArrayBlockingQueue<>(queueCapacity);
//        String[] files = {
//                "brand1.txt",
//                "brand2.txt",
//                "brand3.txt",
//                "brand4.txt",
//                "brand5.txt"
//        };
//
//        for (String file : files) {
//            Thread t = new Thread(new FileToQueueRunnable(file, queue));
//            t.start();
//        }
//
//        for (int i = 0; i < files.length; i++) {
//            try {
//                my_first_interface vehicle = queue.take();
//                System.out.println("Из очереди получено: " + vehicle.getBrand());
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//                System.out.println("Главный поток прерван");
//                break;
//            }
//        }
        
        
        
       
        
    }
}