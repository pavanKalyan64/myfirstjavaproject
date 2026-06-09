package com.collections.functional;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class TestSumOfSquares {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
		Function<List<Integer>, Integer> fn = l -> {
			int sum = 0;
			for (Integer n : l) {
				sum = sum + (n * n);
			}
			return sum;
		};
		System.out.println(fn.apply(list));
	}

}
