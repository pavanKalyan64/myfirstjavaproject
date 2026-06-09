package com.labs;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Number");
		int n = sc.nextInt();
		int r = 0;
		int temp = n;
		n = n * n;
		int sum = 0;
		while (n != 0) {
			r = n % 10;// 81%10=1,8%10=8
			n = n / 10;// 81/10=8,
			sum = r + sum;

		}
		if (sum == temp) {
			System.out.println("Given Number is Neon");
		} else {
			System.out.println("Given Number is Not Neon");
		}

	}

}
