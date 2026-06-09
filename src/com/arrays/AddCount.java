package com.arrays;

import java.util.Arrays;

public class AddCount {

	public static void main(String[] args) {
		int[] arr = { 1, 12, 133, 244, 2 };

		for (int i = 0; i < arr.length; i++) {
			arr[i] = arr[i] + arr[i];
			arr[i] = arr[i] * 10;

		}
		System.out.println(Arrays.toString(arr));

	}

}
