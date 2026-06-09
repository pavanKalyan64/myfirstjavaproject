package com.oops.inheritence;

class Employee {

    void work() {
        System.out.println("Employee working");
    }
}

class Developer extends Employee {

    void code() {
        System.out.println("Developer coding");
    }
}

public class TestSingleInheritance {

    public static void main(String[] args) {

        Developer d = new Developer();

        d.work();
        d.code();
    }
}
