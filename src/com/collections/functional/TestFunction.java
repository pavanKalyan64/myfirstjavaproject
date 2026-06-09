package com.collections.functional;

import java.util.function.Function;

public class TestFunction {

	public static void main(String[] args) {

		System.out.println("Main method Started");
		Function<Integer, Integer> f = i -> i * i * i;
		System.out.println(f.apply(10));// apply method is taking one value and returns

		Function<String, Integer> f1 = s -> s.length();
		System.out.println(f1.apply("Pavan"));

		Function<String, String> f2 = s -> s.toUpperCase();
		System.out.println(f2.apply("pavan kalyan"));

		Function<Integer, String> f3 = s -> String.valueOf(s) + "Java";
		System.out.println(f3.apply(100));
		
		Function<Integer, String> f4 = s -> s + s+"Java"+s+s;
		System.out.println(f4.apply(100));
	}

}
