package com.labs;

public class Duplicate {

	public static void main(String[] args) {

		int[] arr = { 5, 2, 3, 5, 2, 1, 5 };  // 0,1,2,3,4,5,6

		for (int i = 0; i <arr.length; i++) {

			int count = 0;
			for (int j = i + 1; j<arr.length; j++) {

				if (arr[i] == arr[j]) {
					count++;

				}
			}
			if (count == 1) {
				System.out.println(arr[i] + "");
			}
		}

	}

}
