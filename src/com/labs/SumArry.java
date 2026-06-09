package com.labs;

public class SumArry {

	public static void main(String[] args) {

		int[] arr = { 12, 51, 1, 101, 57 };

		for (int i = 0; i < arr.length; i++) {

			int temp = arr[i];
			int sum = 0;

			// Calculate sum of digits
			while (temp != 0) {
				int r = temp % 10;
				sum = sum + r;
				temp = temp / 10;

			}

			// Append sum to original number
			String s = arr[i] + "" + sum;
			arr[i] = Integer.parseInt(s);
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}