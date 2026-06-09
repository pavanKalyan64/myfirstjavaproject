package com.exam;

class A {

	private int x = 10;

	int getX() {
		return x;

	}
}

class B {
	int x = 20;

	void display() {
		int x = 30;
		A a = new A();
		System.out.println(x);
		System.out.println(this.x);
		System.out.println(a.getX());
	}
}

public class Week21Q2 {

	public static void main(String[] args) {
		B obj = new B();
		obj.display();

	}

}
