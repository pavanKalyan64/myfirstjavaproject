package com.collections.set;

import java.util.HashSet;
import java.util.Set;
//Find common elements btw two sets if integers
public class TestCommon {

	public static void main(String[] args) {
		
		Set<Integer>s1=new HashSet<>();
		s1.add(10);
		s1.add(20);
		s1.add(30);
		
		Set<Integer>s2=new HashSet<>();
		s2.add(10);
		s2.add(40);
		s2.add(50);
		
		s1.retainAll(s2);
		System.out.println(s1);
		
		
	}

}
