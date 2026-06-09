package com.forloop;

import java.util.Scanner;

public class ForMethod {

	static void factor(int n) {
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started!!");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		factor(n);
	}
}
