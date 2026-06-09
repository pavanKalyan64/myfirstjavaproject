package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestRemove {

	public static void main(String[] args) {

		Collection<Integer> numbers = new ArrayList<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(40);

//		for (Integer i : numbers) {
//			System.out.print(i+" ");
//		}
		
		Iterator<Integer> num=numbers.iterator();
		
		while(num.hasNext()) {
//			Integer s=num.next();
//			System.out.println(s);
			if(num.next()==30) {
				num.remove();
			}
			
		}System.out.println(numbers);

	}

}
