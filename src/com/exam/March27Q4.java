package com.exam;

public class March27Q4 {

	public static void main(String[] args) {
		try {
			try {
				String n = null;
				System.out.println(n.length());
			} catch (Exception e) {
				System.out.println("Null Error");
			}

		} catch (Exception e) {
			System.out.println("exception");
		}
	}

}
