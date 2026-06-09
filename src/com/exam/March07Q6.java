package com.exam;

public class March07Q6 {

	public static void main(String[] args) {

		int count = 1;

		for (int i = 0; i < 6; i++) {
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}

			for (int k = 0; k < 6 - i; k++) {
				if (count < 10) {
					System.out.print(count + " ");
				} else if (count % 2 == 0) {
					System.out.print(0 + " ");
				} else {
					System.out.print(9 + " ");
				}

				count++;

			}

			System.out.println();
		}
	}
}
