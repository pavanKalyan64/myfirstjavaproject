package com.ExceptionHandling;

public class TestStringToInteger {

	public static void main(String[] args) {
		String user = "123a";

		try {
			int number = Integer.parseInt(user);
			System.out.println(number);
		} catch (NumberFormatException e) {
			System.out.println(e.getMessage());
		}

	}

}
