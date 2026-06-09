package com.Stringhandling;

import java.util.Scanner;

public class MaxOccurance {

	public static void main(String[] args) {
		System.out.println("Main method Started!");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a String");
		String name = sc.next();// abbccc

		int[] arr = new int[127];// 0,1,2,3,----127

		for (int i = 0; i < name.length(); i++) {
			arr[name.charAt(i)] = arr[name.charAt(i)] + 1;
			// name.charAt(i)
			// name.charAt(0)
			// a=ascee value 97
		}

		int max = -1;
		char maxChar = ' ';

		for (int i = 0; i < name.length(); i++) {

			if (arr[name.charAt(i)] > max) {
				max = arr[name.charAt(i)];
				maxChar = name.charAt(i);
			}
		}

		System.out.println("Max occurrence Character : " + maxChar);

	}

}
