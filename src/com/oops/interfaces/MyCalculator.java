package com.oops.interfaces;

public class MyCalculator implements Calculator {

	@Override
	public void add(int a, int b) {
		int sum = a + b;
		System.out.println("Sum: " + sum);
	}

	@Override
	public void sub(int a, int b) {
		int sub = a - b;
		System.out.println("Sub: " + sub);
	}

	@Override
	public void Mul(int a, int b) {
		int mul = a * b;
		System.out.println("Mul: " + mul);
	}

	@Override
	public void divi(int a, int b) {
		int div = a / b;
		System.out.println("Div: " + div);
	}

	@Override
	public void modul(int a, int b) {
		int modul = a % b;
		System.out.println("Modulas: " + modul);
	}
	
	

}


