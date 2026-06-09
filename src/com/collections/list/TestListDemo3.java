package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo3 {

	public static void main(String[] args) {
		//constructs empty list with an initial capacity is 10
		//ArrayList internally using one DataStructure name Called Re-Sizable Array
		//Whenever we add additional value the capacity wi increase like below
		//current capacity*3/2
		//10*3/2=15
		
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(30);
		System.out.println(list);
	}

}
