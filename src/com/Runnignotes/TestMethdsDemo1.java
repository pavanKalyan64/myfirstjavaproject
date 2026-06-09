package com.Runnignotes;
//no return + no arguments

public class TestMethdsDemo1 {

	void show() {
		System.out.println("Student");
	}

	public static void main(String[] args) {
		System.out.println("Main Method Started!");

		TestMethdsDemo1 t = new TestMethdsDemo1();
		welcome();
		TestMethdsDemo1.welcome();
		t.show();

		System.out.println("Main Method Ended!");

	}

	public static void welcome() {
		System.out.println("Welcome To java!");

	}

}
