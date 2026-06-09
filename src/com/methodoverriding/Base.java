package com.methodoverriding;

class Bank {
	int rate = 5;

	String getRate() {
		return rate + "%";

	}

}

class Sbi extends Bank {
	int rate = 10;

	@Override
	String getRate() {
		return rate + "%";

	}
}

class Hdfc extends Bank {
	int rate = 11;

	@Override
	String getRate() {
		return rate + "%";

	}

}

class Icic extends Bank {
	int rate = 12;

	@Override
	String getRate() {
		return rate + "%";

	}

}

public class Base {

	public static void main(String[] args) {
		Sbi s = new Sbi();
		Hdfc h = new Hdfc();
		Icic i = new Icic();
		System.out.println("SBI->" + s.getRate());
		System.out.println("HDFC->" + h.getRate());
		System.out.println("ICIC->" + i.getRate());

	}

}
