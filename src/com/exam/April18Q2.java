package com.exam;

import java.util.ArrayList;
import java.util.List;

public class April18Q2 {

	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<>();
		list1.add(10);
		list1.add(20);

		List<Integer> list2 = new ArrayList<>();
		list2.add(10);
		list2.add(20);
		list2.add(30);
		list2.addAll(list1);
		System.out.println("List after merging: " + list2);
		if (list2.containsAll(list1)) {
			System.out.println("List2 contains all elements of list1");
		}

	}

}
