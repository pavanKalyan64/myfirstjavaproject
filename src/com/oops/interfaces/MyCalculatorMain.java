package com.oops.interfaces;

public class MyCalculatorMain {

	public static void main(String[] args) {
		Calculator c = new MyCalculator();

		c.add(43, 22);
		c.sub(43, 22);
		c.Mul(43, 22);
		c.divi(43, 22);
		c.modul(43, 22);
	}

}
