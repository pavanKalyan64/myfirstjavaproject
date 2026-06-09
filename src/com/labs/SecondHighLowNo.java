package com.labs;

public class SecondHighLowNo {

	public static void main(String[] args) {
		int arr[] = { 1, 1, 2, 4, 3, 1, 9, 3, 2, 4, 1, 2, 3 };
		int maxcount = 0;
		int value = 0;

		boolean rep[] = new boolean[arr.length];

		for (int i = 0; i < arr.length; i++) {

			if (rep[i]) {
				continue;
			}

			int count = 1;

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] == arr[i]) {
					count++;
					rep[j] = true;

				}

			}
			if (count > maxcount) {
				maxcount = count;
				value = arr[i];

			}

		}

		System.out.println(value + " maxcount : " + maxcount);
		// -------- Second Maximum Logic (Corrected) --------
		int max = Integer.MIN_VALUE;
		int secondmax = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > max) {
				secondmax = max; // old max becomes second max
				max = arr[i];

			} else if (arr[i] > secondmax && arr[i] != max) {
				secondmax = arr[i];
			}
		}

		int min = Integer.MAX_VALUE;
		int secondmin = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] < min) {
				secondmin = min;
				min = arr[i];
			}
			if (arr[i] < secondmin && arr[i] != min) {
				secondmin = arr[i];
			}
		}
		System.out.println("Second Min: " + secondmin);

		System.out.println("Second Max : " + secondmax);
	}
}
