package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TsetListDuplicate {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(10);
		list.add(50);
		list.add(10);
		
		List<Integer> list1 = new ArrayList<>();
		
			for(int i=0;i<list.size();i++) {
				if(list1.contains(list.get(i))) {
					continue;
				}else {
					list1.add(list.get(i));
				}
			}
			System.out.println(list1);
			
		
		System.out.println(list);
	}

}
