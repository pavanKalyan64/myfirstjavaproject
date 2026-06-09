package com.arrays;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		System.out.println("Main Method Started");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Num");

		int n = sc.nextInt();

		int r = 0;
		int temp = n;
		int rev = 0;
		while (n != 0) {
			r = n % 10;
			rev = rev * 10 + r;
			n = n / 10;
		}
		if (temp == rev) {
			System.out.println("The given number is palindrome");
		} else {
			System.out.println("The give no is Not Palindrome");
		}
	}

}
