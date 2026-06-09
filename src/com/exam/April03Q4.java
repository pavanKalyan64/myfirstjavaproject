package com.exam;

public class April03Q4 {

	public static void main(String[] args) {
		String s = "one,two,three,four";
		String[] a2 = s.split(",", 2);
		System.out.println(a2.length);
		System.out.println(a2[0]);
	}

}
