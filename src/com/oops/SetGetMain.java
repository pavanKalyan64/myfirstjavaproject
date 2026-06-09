package com.oops;

import java.util.Scanner;

class SetGet {
	private String username;
	private String password;

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUsername() {
		return username;
	}

	public void setPassword(String password) {
		if (password.length() > 6) {
			this.password = password;
		} else {
			System.out.println("Your password is Weak Password");
		}

	}

	public String getPassword() {
		return password;
	}

}

public class SetGetMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Username");

		SetGet s = new SetGet();
		s.setUsername(sc.next());
		System.out.println("Enter Password");
		s.setPassword(sc.next());
		System.out.println("*************Your Details**********");
		System.out.println(s.getUsername());
		System.out.println(s.getPassword());
	}

}
