package com.arrays;

public class NearestNumber {

	public static void main(String[] args) {

		int[] arr = { 22, 33, 55, 66, 77, 88 };

		for (int i = 0; i < arr.length; i++) {
			int rem = arr[i] % 10;
			if (rem <= 5) {
				arr[i] = arr[i] - rem;
			} else {
				arr[i] = arr[i] + (10 - rem);
			}
			System.out.println(arr[i]);
		}
	}

}
