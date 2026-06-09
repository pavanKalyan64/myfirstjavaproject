package com.methodoverriding;

class TestA {

	public static void main(String[] args) {
		System.out.println("jfy");
	}
}

class TestB extends TestA {

	public static void main(String[] args) {
		System.out.println("hdtfyu");
	}

}

public class SataticMethod1 {

	public static void main(String[] args) {

		TestA obj1 = new TestA();
		TestB obj2 = new TestB();

		obj1.main(args);
		obj2.main(args);

	}
}