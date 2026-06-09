package com.collections.functional;

import java.util.function.Predicate;

//WAP whethere the give number is even or not
public class TestPredicate {

	public static void main(String[] args) {
		System.out.println("Main method started");

		Predicate<Integer> p = i -> i % 2 == 0;
		System.out.println(p.test(10));
		System.out.println(p.test(11));// test method is checking condition and return boolean

		Predicate<String> p1 = s -> s.length() > 5;
		System.out.println(p1.test("Pavankalyan"));
		System.out.println(p1.test("Pavan"));
	}

}
