package com.labs;

import java.util.Scanner;

public class Scholarship {

	public static void main(String[] args) {
		System.out.println("Main Method Started!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Marks: ");
		int marks = sc.nextInt();

		System.out.println("Enter Your Attendance: ");
		double attendance = sc.nextDouble();

		if (marks > 50 && marks < 100 && attendance > 80 && attendance < 100) {
			System.out.println("Your are Eligible For Scholarship of ₹10,000");

		} else {
			System.out.println("Your are not Eligible For Scholarship");
		}

	}

}
