
package com.labs;

/*Java
Write Java Program to Find Nth Fibonacci Number
fibonacci series: 0 1 1 2 3 5 8 13 
input: 7
output: 8*/
import java.util.Scanner;

public class FiboNacci {

	public static void main(String[] args) {
		System.out.println("Maain Method Sarted!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();
		int first = 0;
		int second = 1;

		int i = 0;

		int sum = 0;

		System.out.print(first+" ");
		System.out.print(second+" ");

		while (i <= n - 2) {
			sum = first + second;
			System.out.print(sum + " ");

			first = second;
			second = sum;

			i++;
		}
	}

}
