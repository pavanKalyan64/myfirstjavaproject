package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestSubList {

	public static void main(String[] args) {
		 List<Integer> list=new ArrayList<>();
		 list.add(10);
		 list.add(20);
		 list.add(30);
		 list.add(40);
		 System.out.println(list);
		List<Integer> slist= list.subList(0, 2);
		 System.out.println(slist);//10 20 
		 slist.remove(0);//remove 0 index
		 System.out.println(list);
		 
		 
	}

}
