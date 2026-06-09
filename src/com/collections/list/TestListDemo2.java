package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo2 {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		//list.add(4, 40);//java.lang.IndexOutOfBoundsException: Index: 4, Size: 3
		System.out.println(list);
	}

}
