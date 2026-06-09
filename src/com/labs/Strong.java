package com.labs;

import java.util.Scanner;

public class Strong {
	static boolean isStrongnumber(int n) {
		boolean status = false;
		int r = 0;
		int temp = n;
		int sum = 0;

		while (n == 0) {
			r = n % 10;// 145%10=5,14%10=4,1%10=1
			n = n / 10;// 145/10=14,14/10=1,1/10
			int fact = 1;
			for (int i = 1; i <= r; i++) {
				fact = fact * i;

			}
			sum = sum + fact;
		}
		if (sum == temp) {
			status = true;
		}
		return status;

	}

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Number");
		int n = sc.nextInt();

		boolean status = isStrongnumber(n);
		if (status) {
			System.out.println("The Given Number is Strong Number");
		} else {
			System.out.println("The Given Number is Not strong Number");
		}
	}

}
