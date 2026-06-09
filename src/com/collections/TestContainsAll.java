package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestContainsAll {

	public static void main(String[] args) {

		Collection<String> c1 = new ArrayList<>();

		c1.add("Pavan");
		c1.add("Kalyan");
		c1.add("Bharath");
		
		Collection<String> c2 = new ArrayList<>();
		c2.add("Pavan");
		c2.add("Pavan");
		c2.add("Kalyan");
		c2.add("Bharath");
//		c2.add("Vishnu");
		
		System.out.println(c1.containsAll(c2));

	}

}
