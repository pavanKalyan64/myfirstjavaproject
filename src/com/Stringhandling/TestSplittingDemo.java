package com.Stringhandling;

public class TestSplittingDemo {

	public static void main(String[] args) {
		String name = "Hello World My Name is Pavan Kalyan";

		String[] str = name.split("\\s");

		for (String s : str) {
			System.out.print(s+" ");
		}
	}

}
