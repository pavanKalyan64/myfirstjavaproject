package com.arrays;

public class Numbers {

	public static void main(String[] args) {
		int[] number = { 1, 2, 3, 4, 5, 6, 7 };

		for (int i = 0; i < number.length; i++) {

			if (number[i] % 2 == 0) {
				number[i] = number[i] * number[i];
			} else {
				number[i] = number[i] * 2;
			}
		}

		for (int i = 0; i < number.length; i++) {
			System.out.println(number[i]);
		}

	}
}
