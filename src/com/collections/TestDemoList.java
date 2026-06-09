package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestDemoList {

	public static void main(String[] args) {
		List<Integer> list1=new ArrayList<>();
		list1.add(50);
		list1.add(20);
		list1.add(10);
		list1.add(80);
		
		List<Integer> list2=new ArrayList<>();
		list2.add(10);
		list2.add(20);
		list2.add(10);
		list2.add(30);
		
		List<Integer> list3=new ArrayList<>();
		list3.add(10);
		list3.add(20);
		list3.add(30);
		list3.add(40);
		
		List<Integer> list4=new ArrayList<>(list1);
		
		list4.retainAll(list2);
		list4.retainAll(list3);
		System.out.println(list4);
		
	}

}
