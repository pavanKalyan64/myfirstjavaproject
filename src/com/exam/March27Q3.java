package com.exam;

public class March27Q3 {

	public static void main(String[] args) {
		try {
			int[] arr = { 123 };
			System.out.println(arr[3]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Arry Error");
		} finally {
			System.out.println("Final Block");
		}
	}

}
