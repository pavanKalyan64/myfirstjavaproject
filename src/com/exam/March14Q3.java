package com.exam;
//In Java, method overloading requires different parameters.
public class March14Q3 {
	void display(int a) {
		System.out.println("int");
	}

//	void display(int a) {
//		System.out.println("again int");
//	}

	public static void main(String[] args) {
		March14Q3 m3=new March14Q3();
		m3.display(10);
	}

}
