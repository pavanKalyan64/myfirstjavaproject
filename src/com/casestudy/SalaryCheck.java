package com.casestudy;

import java.util.Scanner;

// Custom Exception
class LowSalaryException extends Exception {
	public LowSalaryException(String message) {
		super(message);
	}
}

public class SalaryCheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter salary:");
			double salary = sc.nextDouble();

			if (salary < 10000) {
				throw new LowSalaryException("Salary must be at least 10,000");
			}

			System.out.println("Valid Salary: " + salary);

		} catch (LowSalaryException e) {
			System.out.println("Error: " + e.getMessage());
		}

		sc.close();
	}
}
