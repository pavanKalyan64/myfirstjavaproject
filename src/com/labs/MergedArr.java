package com.labs;

public class MergedArr {

	public static void main(String[] args) {
		int arr1[] = { 1, 2, 3 };
		int n1 = arr1.length;

		int arr2[] = { 4, 5, 6, 7 };
		int n2 = arr2.length;

		int[] result = new int[n1 + n2];

		for (int i = 0; i < n1; i++) {
			result[i] = arr1[i];
		}
		for (int i = 0; i < n2; i++) {
			result[i+3] = arr2[i];
		}
		for (int j = 0; j < result.length; j++) {
			System.out.print(result[j]+" ");
		}

	}
}
