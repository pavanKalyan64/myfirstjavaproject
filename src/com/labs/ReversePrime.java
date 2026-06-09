package com.labs;

public class ReversePrime {

	public static void main(String[] args) {
		int arr[] = { 11, 14, 13, 7, 21, 2, 4 };

		for (int i = 0; i < arr.length; i++) {

			boolean prime = true;
			if (arr[i] == 0 || arr[i] == 1) {
				prime = false;
			}

			for (int j = 2; j < arr[i]; j++) {
				if (arr[i] % j == 0) {
					prime = false;
					break;
				}
			}

			if (prime) {
				int tmp = arr[i];
				int r = 1;
				int sum = 0;

				while (tmp != 0) {
					r = tmp % 10;// 11%10=1,1%10=1 14%10=4,1%10=1
					tmp = tmp / 10;// 11/10=1,1/10=0 14/10=1
					sum = r * 10 + r;
				}

				if (prime) {
					System.out.println(arr[i]);
				}
			}
		}
	}

}
