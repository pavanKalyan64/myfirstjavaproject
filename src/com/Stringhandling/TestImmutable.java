package com.Stringhandling;

final class StudentA{
    private final String name;

    public StudentA(String name) {
        this.name = name;
    }

    // Only getter
    public String getName() {
        return name;
    }
}

public class TestImmutable {
    public static void main(String[] args) {

        Student s = new Student("Pavan");

        System.out.println("Name: " + s.getName());

        // No way to modify name
        // s.name = "Kumar"; ❌ Error
    }
}
