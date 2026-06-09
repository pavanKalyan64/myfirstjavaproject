package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TestSubList {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("Pavan");
		list.add("Kalyan");
		list.add("Vishnu");
		list.add("Bharath");

		System.out.println(list);
		List<String> slist = list.subList(0, 3);
		
		System.out.println(slist);
		slist.remove(1);//whenever we use sunList in that list we remove any element it's impact on list
		System.out.println(list);
	}

}
