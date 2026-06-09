package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {

		Collection<String> c1 = new ArrayList<>();
		c1.add("Pavan");
		c1.add("Kalyan");

		Collection<String> c2 = new ArrayList<>();
		c2.add("Bharath");
		c2.add("Vishnu");
		// add all elements of list2 into list1
		c1.addAll(c2);

		System.out.println(c1);
	}

}
