package com.labs;

public class Leader {

	public static void main(String[] args) {

		int[] arr = { 16, 17, 4, 3, 5, 2 };

		System.out.println("Leader elements are:");

		int temp = 0;

		for (int i = arr.length; i > 0; i--) {
			if (temp < arr[i - 1]) {
				temp = arr[i - 1];
				System.out.print(temp + " ");
			}
		}
	}

}
