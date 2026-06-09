package com.labs;

import java.util.Scanner;

public class Methods {
	static int Addition(int a, int b) {
		System.out.println("Addition of a and b is: ");
		System.out.println(Subtraction(a, b));
		return a + b;

	}

	static int Subtraction(int a, int b) {
		System.out.println("Subtraction of a and b is: ");
		System.out.println(Multiplication(a, b));
		return a - b;

	}

	static int Multiplication(int a, int b) {
		System.out.println("Multiplication of a and b is: ");
		return a * b;

	}

	 void main(String[] args) {
		Methods m = new Methods();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Value of a: ");
		int a = sc.nextInt();
		System.out.println("Enter Value of b: ");
		int b = sc.nextInt();

		System.out.println(Addition(a, b));
		System.out.println(Subtraction(a, b));
		System.out.println(Multiplication(a, b));

		sc.close();

	}

}
