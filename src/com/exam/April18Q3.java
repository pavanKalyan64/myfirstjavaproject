package com.exam;

import java.util.ArrayList;
import java.util.List;

public class April18Q3 {

	public static void main(String[] args) {
		List<String> list1 = new ArrayList<>();
		list1.add("A");
		list1.add("B");

		List<String> list2 = new ArrayList<>();
		list2.add("A");
		list1.add("B");
		if (list1.hashCode() == list2.hashCode()) {
			System.out.println("List are likely equal");
		} else {
			System.out.println("Lists are different");
		}
		list2.clear();
		System.out.println("List after clear: " + list2);
	}

}
