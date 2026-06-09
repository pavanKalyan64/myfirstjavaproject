package com.arrays;

public class Count {

	public static void main(String[] args) {
		int[] arr = { 12, 322, 332, 122, 52 };

		int count = 0;

		for (int i = 0; i < arr.length; i++) {

			int r = 0;

			while (arr[i] != 0) {

				r = arr[i] % 10;
				arr[i] = arr[i] / 10;

				if (r == 2) {
					count++;

				}

			}
		}
		System.out.println(count);
	}
}
