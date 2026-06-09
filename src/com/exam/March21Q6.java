package com.exam;

public class March21Q6 {

	public static void main(String[] args) {

		int arr[] = { 10, 20, 30, 40, 50, 60 };

		int result[] = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {

			if (i == 0) {
				result[i] = arr[i] + arr[i + 1]; // first
			} else if (i == arr.length - 1) {
				result[i] = arr[i] + arr[i - 1]; // last
			} else {
				result[i] = arr[i] * 2; // middle elements
			}
		}

		// Print result
		System.out.print("Output: {");
		for (int i = 0; i < result.length; i++) {
			System.out.print(result[i]);
			if (i < result.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("}");
	}
}
