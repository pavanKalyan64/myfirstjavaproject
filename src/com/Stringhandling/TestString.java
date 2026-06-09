package com.Stringhandling;

public class TestString {

	public static void main(String[] args) {
		String name = "Java";
		name.concat("Pavan");

		System.out.println(name);

		String str = new String("Kalyan");
		str.concat("my");
		System.out.println(str);

//		StringBuilder s="Pavan";//Type mismatch: cannot convert from String to StringBuilder
//		System.out.println(s);

		String str1 = new String();
		System.out.println(str1);

		System.out.println("Main Method ended");
	}

}
