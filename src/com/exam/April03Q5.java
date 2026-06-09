package com.exam;

public class April03Q5 {

	public static void main(String[] args) {
		String s = "java full stack";
		String[] arr = s.split(" ");

		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}

}
