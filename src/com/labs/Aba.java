package com.labs;

public class Aba {

	public int a = 10;
	public String b = "pavan";
	void disply() {
		System.out.println("Method called");
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Aba g = new Aba();
		System.out.println(g.a);
		System.out.println(g.b);
		g.disply();
	}

}
