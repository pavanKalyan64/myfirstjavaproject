package com.labs;

import java.util.Scanner;

public class Spy {

	static int sumof(int n) {
		int r = 0;
		int sum = 0;

		while (n != 0) {
			r = n % 10;
			n = n / 10;
			sum = sum + r;
		}

		return sum;

	}

	static int product(int temp) {
		int r = 0;
		int prod = 1;
		while (temp != 0) {
			r = temp % 10;
			temp = temp / 10;

			prod = prod * r;

		}

		return prod;
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started!!");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a NUmber");
		int n = sc.nextInt();

		int sum = sumof(n);
		int prod = product(n);

		if (sum == prod) {
			System.out.println("Given Number Is Spy	Number");
		} else {
			System.out.println("Given Number is Not Spy number");
		}

	}

}
