package com.collections.functional;

import java.util.function.BiPredicate;

public class TestBiPredicate {
	public static void main(String[] args) {
		BiPredicate<Integer, Integer> b1 = (marks, attendance) -> marks > 85 && attendance > 75;
		if (b1.test(90, 76)) {
			System.out.println("Your Eligible");
		} else {
			System.out.println("Your are not eligible");
		}
	}

}
