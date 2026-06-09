package com.oops;

import java.util.Scanner;

public class Loan {
	static Scanner sc = new Scanner(System.in);

	String getCustomerName() {

		System.out.println("Enter Your Name:");
		String name = sc.nextLine();
		return name;

	}

	double getCustomerSalary() {

		System.out.println("Enter Your Salary:");

		double salary = sc.nextDouble();
		return salary;
	}

	int getAge() {

		System.out.println("Enter your Age:");
		int age = sc.nextInt();
		return age;

	}

	int getCiblilScore() {
		System.out.println("Enter Your Cibil Score:");
		int cibil = sc.nextInt();
		return cibil;

	}

	String getRoi() {
		return "9.5%";

	}

	static boolean isValidMobile() {
		System.out.println("Enter Your Mobile Number:");
		String mobile = sc.next();

		boolean isValid = mobile.matches("[6-9][0-9]{9}");

		if (isValid) {
			System.out.println("Your Moblie Number Is Valid");
			return true;
		} else {
			System.out.println("Invalid Mobile No");
			return false;
		}

	}

	static boolean isValidAadhar() {
		System.out.println("Enter Your Aadhar No:");
		String Aadhar = sc.next();

		boolean isValid = Aadhar.matches("[0-9]{12}");

		if (isValid) {
			System.out.println("Your Aadhar Is Valid");
			return true;
		}

		else {
			System.out.println("Invalid Aadhar ");
			return false;
		}

	}

	static boolean isValidPan() {
		System.out.println("Enter Your Pan No:");
		String Pan = sc.next();

		boolean isValid = Pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");

		if (isValid) {
			System.out.println("Your Pan is Valid");
			return true;
		} else {
			System.out.println("Invalid Pan No:");
			return false;
		}

	}

}
