package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestRetainAll {

	public static void main(String[] args) {
		Collection<String> fruits = new ArrayList<>();
		fruits.add("Orange");
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("Grapes");
		fruits.add("Apple");

		Collection<String> veggies = new ArrayList<>();
		veggies.add("Onion");
		veggies.add("Brinjal");
		veggies.add("Banana");
		veggies.add("Potato");

		fruits.retainAll(veggies);

		System.out.println(fruits);

		System.out.println(veggies);

		System.out.println(veggies.size());// 4

		Object[] vg = veggies.toArray();
		for (Object v : vg) {
			System.out.print(v + " ");
		}
	}

}
