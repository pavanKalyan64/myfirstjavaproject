package com.Stringhandling;

public class TestEnsureCapacity {

	public static void main(String[] args) {
		StringBuffer str = new StringBuffer();
		System.out.println(str.capacity());// 16

		str.ensureCapacity(10);
		System.out.println(str.capacity());// 16 because we gave 10 capacity if we give above 16 it will give waht you
											// give

		StringBuffer str1 = new StringBuffer();
		System.out.println(str1.capacity());

		str1.ensureCapacity(200);

		StringBuffer sb3 = new StringBuffer("Java is simple");
		sb3.delete(0, 2);
		System.out.println(sb3);// va is simple
		sb3.deleteCharAt(3);
		System.out.println(sb3);// va s simple

		System.out.println(str1.capacity());

		StringBuffer sb4 = new StringBuffer("Java is Simple");
		char[] arr = new char[10];
		sb4.getChars(0, 4, arr, 0);
		System.out.println(arr);// Java
	}

}
