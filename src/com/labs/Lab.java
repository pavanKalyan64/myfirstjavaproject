package com.labs;

public class Lab {
//	Write a Java program to declare variables of all primitive data types as instance variables and print their default values
	byte b;
	short s;
	int i;
	long l;
	float f;
	double d;
	boolean boo;

	public static void main(String[] args) {
		Lab l = new Lab();
		System.out.println(l.b);
		System.out.println(l.s);
		System.out.println(l.i);
		System.out.println(l.l);
		System.out.println(l.f);
		System.out.println(l.d);
		System.out.println(l.boo);
	}

}
