package com.Stringhandling;

public class TestReplaceFirstDemo {

	public static void main(String[] args) {
		String str = "Good Morning ,Good Afternoon,Good Evining,Good Night";
		String st = str.replaceFirst("Good", "Greate");

		System.out.println(st);
	}

}
