package com.oops.abstract1;

// Abstract class
abstract class Vehicles {

    abstract void start();
}

// Car class
class Car extends Vehicles {

    @Override
    void start() {
        System.out.println("Car starts with key");
    }
}

// Bike class
class Bike extends Vehicles {

    @Override
    void start() {
        System.out.println("Bike starts with kick");
    }
}

// Separate Main class
public class Vehicle {

    public static void main(String[] args) {

        Vehicles v1 = new Car();
        Vehicles v2 = new Bike();

        v1.start();
        v2.start();
    }
}