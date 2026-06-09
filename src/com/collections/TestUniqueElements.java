package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestUniqueElements {

	public static void main(String[] args) {

		List<Integer> list1 = new ArrayList<>();
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);

		List<Integer> list2 = new ArrayList<>();
		list2.add(20);
		list2.add(30);
		list2.add(40);
		list2.add(50);

		List<Integer> list3 = new ArrayList<>(list2);
		list3.removeAll(list1);
		System.out.println(list3);

		if (list3.isEmpty()) {
			System.out.println("No Unic Element Found");
		} else {
			System.out.println("Unic Elelemt found");
			System.out.println(list3);

		}

	}

}
