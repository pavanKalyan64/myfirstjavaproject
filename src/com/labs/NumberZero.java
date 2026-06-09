package com.labs;

public class NumberZero {

	public static void main(String[] args) {

		int[] arr = { 1, 0, 2, 3, 0, 5 };

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1; j++) {
				int swap = 0;

				if (arr[j] == 0) {
					swap = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = swap;

				}

			}
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

	}
}
