package com.arrays;

import java.util.Scanner;

public class FiboNacci {

	public static void main(String[] args) {

		System.out.println("Main ethod Started!");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Number");
		int n = sc.nextInt();

		int firstno = 0;
		int secno = 1;
		int count = 2;
		System.out.print(firstno + " ");
		System.out.print(secno + " ");
		int sum = 0;
		int i = 0;
		while (i <= n - 2) {
			sum = firstno + secno;
			System.out.print(sum + " ");
			firstno = secno;
			secno = sum;
			i++;
			count++;
		}
		System.out.println();
		System.out.println(count);
	}

}
