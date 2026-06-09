package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		
		Collection <String> list=new ArrayList<>();
		
		list.add("Pavan");
		list.add("Kalyan");
		
		System.out.println(list.contains("Pavan"));//true 
		System.out.println(list.contains("Bharath"));//false
	}

}
