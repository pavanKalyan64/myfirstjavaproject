package com.exam;

public class March27Q1 {

	public static void main(String[] args) {
		try {
			int a = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Arithemetic");
		} catch (Exception e) {
			System.out.println("Exception");
		}
	}

}
