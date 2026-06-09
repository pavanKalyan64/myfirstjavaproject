package com.casestudy;

public class StudentDetails {

    // Static variables
    static String collegeName;
    static int idCounter;
    static int totalStudents = 0;

    // Instance Variables
    String studentName;
    int studentId;
    String course;

    // Static Block
    static {
        collegeName = "ABC Engineering College";
        idCounter = 1000;
        System.out.println("College Initialized");
    }

    // Instance Block
    {
        System.out.println("New Student Object Created");
        studentId = idCounter++;
        totalStudents++;
    }

    // Constructor
    StudentDetails(String studentName, String course) {
        this.studentName = studentName;
        this.course = course;
    }

    // Instance method to display details
    void display() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Student Id: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student Course: " + course);
        System.out.println();
    }

    // Instance method to display total students
    void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }

    public static void main(String[] args) {
        StudentDetails s1 = new StudentDetails("Pavan", "JFS");
        StudentDetails s2 = new StudentDetails("Kalyan", "JFS");

        s1.display();
        s2.display();

        s1.displayTotalStudents();
    }
}