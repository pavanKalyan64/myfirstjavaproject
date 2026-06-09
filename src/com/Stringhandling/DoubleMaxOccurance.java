package com.Stringhandling;

import java.util.Scanner;

public class DoubleMaxOccurance {

	public static void main(String[] args) {
		System.out.println("Main method Started!");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a String");
		String name = sc.next();

		int[] arr = new int[127];

		for (int i = 0; i < name.length(); i++) {
			arr[name.charAt(i)] = arr[name.charAt(i)] + 1;
		}

		int max = -1;
		char maxChar = ' ';

		// Step 1: find max (same as yours)
		for (int i = 0; i < name.length(); i++) {
			if (arr[name.charAt(i)] > max) {
				max = arr[name.charAt(i)];
			}
		}

		System.out.print("Max occurrence Character : ");

		// Step 2: print all max characters (same style)
		for (int i = 0; i < name.length(); i++) {

			if (arr[name.charAt(i)] == max) {

				boolean alreadyPrinted = false;

				// check duplicate
				for (int j = 0; j < i; j++) {
					if (name.charAt(i) == name.charAt(j)) {
						alreadyPrinted = true;
						break;
					}
				}

				if (!alreadyPrinted) {
					System.out.print(name.charAt(i) + " ");
				}
			}
		}
	}

}
