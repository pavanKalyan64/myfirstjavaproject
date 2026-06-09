package com.exam;
//Cannot make a static reference to the non-static field count

//the variable is instance but we are not access instance variable
//You are trying to access count without an object, which is not allowed. Static context cannot directly access instance variables.
public class March07Q3 {
	int count = 1;
//	static {
//		 count++;
//	}

	public static void main(String[] args) {
		March07Q3 m=new March07Q3();
		March07Q3 m1=new March07Q3();
		System.out.println(m1.count);
	}

}
