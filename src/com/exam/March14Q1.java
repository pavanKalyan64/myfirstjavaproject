package com.exam;
//in this quetion in set the methd we cannot use this key word

public class March14Q1 {
	private int x = 5;

	void setX(int x) {
		x = x;
	}

	int getX() {
		return x;
	}

	public static void main(String[] args) {
		March14Q1 m = new March14Q1();

		m.setX(20);
		System.out.println(m.getX());

	}

}
