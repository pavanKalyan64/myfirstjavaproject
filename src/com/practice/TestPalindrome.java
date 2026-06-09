package com.practice;

import java.util.Scanner;

public class TestPalindrome {

	public static void main(String[] args) {
		System.out.println("Main method Started!");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter A num");

		int n = sc.nextInt();
		int r = 0;
		int temp = n;
		int palin = 0;
		while (n != 0) {
			r = n % 10;
			palin = palin * 10 + r;
			n = n / 10;
		}
		if (temp == palin) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not");
		}
	}

}
