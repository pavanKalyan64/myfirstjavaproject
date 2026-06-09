package com.Stringhandling;

public class TestStringHandling {

	public static void main(String[] args) {

		// String literals strore int to ->Scp (String Constant Pool)
		String s = "Java";// only 1 object created in scp
		System.out.println(s);

		// String literals
		String s1 = "Kalyan";
		System.out.println(s1);// only 1 object created in scp

		String s2 = "Java";
		System.out.println(s == s2);
		System.out.println(System.identityHashCode(s));
		System.out.println(System.identityHashCode(s2));

		// 2 objects created 1 in scp and 2nd in heap
		// 1)Pavan is object created with reference in heap
		// 2)Pavan is object is created in scp without reference
		String s3 = new String("Pavan");

		// o object because Java object already created
		String s4 = "Pavan";
		System.out.println(s3 == s4);

		// 1 ojbect created only in heap area
		String s5 = new String("Pavan");

		System.out.println(s3 == s5);

		System.out.println(System.identityHashCode(s3));
		System.out.println(System.identityHashCode(s5));

	}

}
