package com.exam;

public class March07Q5 {
	int a;
	int b;

	public static void main(String[] args) {
		March07Q5 m = new March07Q5();
		System.out.println(m.setA());
		System.out.println(m.setB());

	}

	public int setA() {
		return a;

	}

	public void getA(int a) {
		this.a = a;
	}

	public int setB() {
		return b;

	}

	public void getB(int b) {
		this.b = b;
	}

}
