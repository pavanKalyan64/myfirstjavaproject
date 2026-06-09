package com.Stringhandling;

public class TestReplaceDemo {

	public static void main(String[] args) {
		String name = "Java is Simple in Vcube at Hyderabad";

		String str = name.replace('i', 'e');
		System.out.println(str);
		
		String str2= "Good Mornig, Good afternoon,Good evinng";
		
		String St=str2.replace("Good", "Greate");
		System.out.println(St);

	}

}
