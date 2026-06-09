package com.practice;

import java.util.Scanner;

public class PalinDrome {

	public static void main(String[] args) {
		System.out.println("Main Method Stated!!");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Number");
		int n = sc.nextInt();
		int r = 0;
		int Palindrome = 0;
		int temp = n;

		while (n != 0) {
			r = n % 10;//121%10=1,12%10=2,1%10=1
			n = n / 10;//121/10=12,12/10=1,1/10=0
			Palindrome = Palindrome * 10 + r;

		}
		if (temp == Palindrome) {
			System.out.println("Given Number Is Palindrome");
		} else {
			System.out.println("Given Number is Not Palindrome");
		}

	}

}
