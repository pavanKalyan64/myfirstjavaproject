package com.labs;

import java.util.Scanner;

public class DigitSum {

	public static void main(String[] args) {
		System.out.println("Main Method Sarted");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = sc.nextInt();
		while (n > 9) {
			int sum = 0;

			while (n != 0) {
				int r = n % 10;// 1234=4,123=3,12=2,1=1 //15=5,1=1
				n = n / 10;// 1234=123,123=12,12=1 //15=1,1=0
				sum = sum + r;

			}

			n = sum;
		}

		if (n == 1) {
			System.out.println("Magic Number ");
		} else {
			System.out.println("Given Number Is Not Magic Number" + n);
		}
	}

}
