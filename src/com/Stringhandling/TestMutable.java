package com.Stringhandling;

class Student {
    private StringBuilder name;

    public Student(String name) {
        this.name = new StringBuilder(name);
    }

    // Only getter method
    public StringBuilder getName() {
        return name;
    }
}

public class TestMutable {
    public static void main(String[] args) {

        Student s = new Student("Pavan");

        System.out.println("Before: " + s.getName());

        // Modifying through getter
        s.getName().append(" Kalyan");

        System.out.println("After: " + s.getName());
    }
}
