package com.methodoverriding;

class Demo {

	Number display() {
		return 22;
	}
}

class Demo1 extends Demo {

	@Override
	Integer display() {
		return 10;
	}
}

public class TestDemo1 {

	public static void main(String[] args) {

		Demo d = new Demo1();

		System.out.println(d.display());
	}
}