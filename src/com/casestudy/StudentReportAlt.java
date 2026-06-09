package com.casestudy;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentReportAlt {

    static final String FILE_NAME = "students.txt";

    // Add student
    public static void addStudent() throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        FileWriter fw = new FileWriter(FILE_NAME, true); // append mode
        fw.write(id + "," + name + "," + marks + "\n");
        fw.close();

        System.out.println("Student added successfully!\n");
    }

    // Display students
    public static void displayStudents() throws IOException {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No records found.\n");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        System.out.println("\nStudent Records:");
        while ((line = br.readLine()) != null) {
            String data[] = line.split(",");
            System.out.println("ID: " + data[0] + ", Name: " + data[1] + ", Marks: " + data[2]);
        }
        br.close();
        System.out.println();
    }

    // Calculate average
    public static void calculateAverage() throws IOException {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No records found.\n");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        double total = 0;
        int count = 0;

        while ((line = br.readLine()) != null) {
            String data[] = line.split(",");
            total += Double.parseDouble(data[2]);
            count++;
        }
        br.close();

        if (count == 0) {
            System.out.println("No data to calculate.\n");
        } else {
            System.out.println("Average Marks: " + (total / count) + "\n");
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("---- Student Report System ----");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    calculateAverage();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!\n");
            }
        }
    }
}
