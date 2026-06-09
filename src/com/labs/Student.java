package com.labs;

public class Student {

	int roll;
	String name;
	short marks;
	boolean passed;
	
	void p1() {
		roll =36;
		name="pavan";
		marks=90;
		passed=true;
		System.out.println(roll);
		System.out.println(name);
		System.out.println(marks);
		System.out.println(passed);
		
		
		
		
	}
	void p2() {
		roll =37;
		name="kalyan";
		marks=10;
		passed=false;
		
		System.out.println(roll);
		System.out.println(name);
		System.out.println(marks);
		System.out.println(passed);
	}void p3() {
		roll =38;
		name="pk";
		marks=50;
		passed=true;
		System.out.println(roll);
		System.out.println(name);
		System.out.println(marks);
		System.out.println(passed);
	}
	
	
	public static void main(String[] args) {
	 Student s1 =new Student();
	 Student s2 =new Student();
	 Student s3 =new Student();
	 s1.p1();
	 s2.p2();
	 s3.p3();
	 
	
	}

}
