package com.Assignment;

import java.util.Scanner;

public class PalinDrome {

	public static void main(String[] args) {
		System.out.println("Main Method Satrted!!");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Number");
		int n = sc.nextInt();
		int r = 0;
		int temp = n;
		int pal = 0;

		while (n != 0) {
			r = n % 10;
			n = n / 10;
			pal = pal * 10 + r;

		}
		if (temp == pal) {
			System.out.println("Given Number Is Palindrome ");
		} else {
			System.out.println("Given Number Is Not Palindrome");
		}

	}

}
