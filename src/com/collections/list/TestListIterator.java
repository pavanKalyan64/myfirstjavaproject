package com.collections.list;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class TestListIterator {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("Pavan");
		list.add("Kalyan");
		list.add("Vishnu");
		list.add("Bharath");

		ListIterator<String> itr = list.listIterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("***********************");

		while (itr.hasPrevious()) {
			System.out.println(itr.previous());
		}
	}

}
