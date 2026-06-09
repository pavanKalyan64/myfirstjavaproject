package com.exam;

public class March27Q6 {

	public static void validate(String username, String password) {

		// Check for null values
		if (username == null || password == null) {
			throw new NullPointerException("Username or Password cannot be null");
		}

		// Check password length
		if (password.length() < 6) {
			throw new IllegalArgumentException("Password must be at least 6 characters long");
		}

		System.out.println("Login Successful!");
	}

	public static void main(String[] args) {

		String username = "pavan";
		String password = "Pavan@11"; // change this to test

		try {
			validate(username, password);
		} catch (NullPointerException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}
