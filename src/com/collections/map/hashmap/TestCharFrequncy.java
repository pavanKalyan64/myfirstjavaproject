package com.collections.map.hashmap;

import java.util.HashMap;
import java.util.Map;

public class TestCharFrequncy {

	public static void main(String[] args) {
		
		String s="PavanKalyan";
		Map<Character,Integer>m=new HashMap<>();
	
		for(int i=0;i<s.length();i++) {
			char letters=s.charAt(i);
			m.put(letters, m.getOrDefault(letters, 0)+1);
		}
		System.out.println(m);
	}
	

}
