package com.java8fea;

public class TestDemo6 {

	public static void main(String[] args) {
		TestStringReverse r = (str) -> new StringBuilder(str).reverse().toString();
		System.out.println(r.rev("Pavan"));
	}

}