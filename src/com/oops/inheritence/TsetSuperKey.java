package com.oops.inheritence;

class Animal {

    String color = "White";

    // No-arg constructor
    Animal() {
        System.out.println("Animal Constructor");
    }
}

class Dog extends Animal {

    String color = "Black";

    // No-arg constructor
    Dog() {

        // Calls parent class constructor
        super();

        System.out.println("Dog Constructor");
    }

    void printColor() {

        System.out.println(color);        // Child class variable
        System.out.println(super.color);  // Parent class variable
    }
}

public class TsetSuperKey {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.printColor();
    }
}
