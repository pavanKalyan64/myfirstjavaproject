package com.labs;

public class Targert9 {

	public static void main(String[] args) {

		int[] arr = { 2, 3, 4, 1, 5, 8, 6, 7 };
		int temp = 0;

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] > arr[i]) { // For descending order
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}

			}

		}

		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if (arr[i] + arr[j] == 9) {
					System.out.println(arr[i]+" "+arr[j]);

				}
			}
		}

	}
}
