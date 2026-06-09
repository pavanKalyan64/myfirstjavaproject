package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TsetListDemo1 {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		//list.add(1, 40);//java.lang.IndexOutOfBoundsException:
		list.add(10);
		list.add(20);
		list.add(30);
		
		System.out.println(list);
	}

}
