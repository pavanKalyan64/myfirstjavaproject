package com.practice;

public class TestReverseString {

	public static void main(String[] args) {
		String str = "Pavan";
		String rev = "";
		/*
		 * String rev = new StringBuilder(str).reverse().toString();
		 * 
		 * System.out.println(rev);
		 */

		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev+str.charAt(i);
		}
		System.out.println(rev);

	}

}
