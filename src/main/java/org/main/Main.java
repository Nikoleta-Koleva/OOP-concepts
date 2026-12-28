package org.main;

import abstraction.CarAbstImpl;
import abstraction.MotorcycleAbstImpl;
import constructor.Animal;
import constructor.Car;
import encapsulation.BankAccount;
import inheritance.ElectricCar;
import inheritance.Motorcycle;
import inheritance.CarInherited;
import polymorphism.*;
import streamapi.StreamApiExamples;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String args[]) {
        // Constructors are special methods used to initialize objects. They have the same name as the class and do not have a return type.
        // Example of using default constructor (no constructor) to create an Animal object
        Animal animal = new Animal();

        animal.species = "lion";
        animal.makeSound();

        // Example of using a constructor to create a Car object
        Car car = new Car();

        car.brand = "Toyota";
        car.model = "Celica";
        car.color = "Blue";

        // Example of using a parameterized constructor to create a Car object
        Car car2 = new Car("Honda", "Civic", "Blue");

        // Example of using non-parameterized constructor to create a Car object
        Car car3 = new Car();

        // Display information about both cars
        car.start();
        car.stop();

        car2.start();
        car2.stop();

        car3.start();
        car3.stop();

        // Encapsulation is a fundamental concept in object-oriented programming that restricts direct access to an object's attributes and methods. It allows you to control how the data is accessed and modified, ensuring that the object's state remains valid and consistent.
        BankAccount account = new BankAccount();

        // Set account owner and initial balance
        account.setOwner("Nikoleta");
        account.deposit(1000);
        account.displayAccountInfo();

        // Deposit money
        account.deposit(500);
        account.displayAccountInfo();

        // Withdraw money
        account.withdraw(200);
        account.displayAccountInfo();
        account.withdraw(2000);
        account.displayAccountInfo();
        account.deposit(-100);

        // Display account information
        account.displayAccountInfo();

        // Inheritance example
        // Create one Car object.
        CarInherited car4 = new CarInherited("Aston Martin", "Valkyrie", 2024, 2);

        // Create one Motorcycle object.
        Motorcycle motorcycle = new Motorcycle("Harley Davidson", "Road glide", 2023, false);

        // Display their information.
        car4.displayCarInfo();
        motorcycle.displayMotorcycleInfo();

        // Call their inherited start() and stop() methods.
        car4.start();
        car4.stop();

        motorcycle.start();
        motorcycle.stop();


        ElectricCar electricCar =
                new ElectricCar("Tesla", "Model 3", 2025, 75, 60);

        electricCar.displayElectricCarInfo();
        electricCar.chargeBattery();
        electricCar.displayElectricCarInfo();

        // Runtime polymorphism - overriding methods
        Vehicle vehicle1 = new CarInheritedPol("Ford", "Mustang", 2022, 2);
        Vehicle vehicle2 = new MotorcyclePol("Kawasaki", "Ninja", 2021, false);

        vehicle1.start();
        vehicle2.start();

        // Compile time polymorphism - method overloading
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(10, 20));
        System.out.println(calculator.add(5.5, 10.5));
        System.out.println(calculator.add(5, 10, 15));

        // Examples
        Vehicle vehicle3 = new CarInheritedPol("Toyota", "Corolla", 2022, 4);
        Vehicle vehicle4 = new MotorcyclePol("Harley Davidson", "Road Glide", 2023, false);
        Vehicle vehicle5 = new ElectricCarPol("Tesla", "Model 3", 2025, 75, 60);

        vehicle1.start();
        vehicle2.start();
        vehicle3.start();

        vehicle1.displayInfo();
        vehicle1.displayInfo(true);

        // Abstract classes cannot be instantiated directly. They are meant to be subclassed, and their abstract methods must be implemented by the subclasses.
        // Testing abstract classes and methods
        CarAbstImpl car5 = new CarAbstImpl("BMW", "X5");
        MotorcycleAbstImpl motorcycle2 = new MotorcycleAbstImpl("Ducati", "Panigale V4");

        car5.start();
        motorcycle2.start();

        // ArrayList to store car names
        List<String> carList = new ArrayList<>();
        carList.add("Ford");
        carList.add("Chevrolet");
        carList.add("Toyota");

        // Stream API to process the car names
        Stream<String> carStream = carList.stream();
        carStream.forEach(System.out::println);

        // List - different implementations
        List<String> motorCycleList = List.of("Harley Davidson", "Ducati", "Kawasaki");
        Stream<String> motorCycleStream = motorCycleList.stream();
        motorCycleStream.forEach(System.out::println);

        // Stream API examples
        StreamApiExamples streamApiExamples = new StreamApiExamples();
        streamApiExamples.combinedExample();
    }
}