package com.casestudy;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		System.out.println("Main Method Started!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number");
		double i1 = sc.nextDouble();
		System.out.println("Enter Second Number");
		double i2 = sc.nextDouble();
		System.out.println("Choose An Option");
		System.out.println("Enter 1 Addition");
		System.out.println("Enter 2 Subtraction");
		System.out.println("Enter 3 Multiplication");
		System.out.println("Enter 4 Division");
		System.out.println("Enter 5 Modulas");

		System.out.println("Enter Your Choice");
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			System.out.println("Addition: " + (i1 + i2));
			break;
		case 2:
			System.out.println("Subtraction: " + (i1 - i2));
			break;
		case 3:
			System.out.println("Multiplication: " + (i1 * i2));
			break;
		case 4:
			if (i2 != 0) {
				System.out.println("Division: " + (i1 / i2));
			} else {
				System.out.println("Division by zero is not allowed");
			}
			break;
		case 5:
			if (i1 != 0 && i2 != 0) {
				System.out.println("Modular " + (i1 % i2));
			} else {
				System.out.println("Modulas by zero is not allowed");
			}
			break;
		}

	}

}
