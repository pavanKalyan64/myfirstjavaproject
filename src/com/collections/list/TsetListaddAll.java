package com.collections.list;

import java.util.ArrayList;
import java.util.List;

public class TsetListaddAll {

	public static void main(String[] args) {
		
		List<String>team1=new ArrayList<>();
		team1.add("Abhishek");
		team1.add("Klassen");
		team1.add("Pat");
		team1.add("Head");
		
		System.out.println(team1);
		
		List<String>team2=new ArrayList<>();
		team2.add("Pavan");
		team2.add("Surya");
		team2.add("Kiran");
		System.out.println(team2);
		
		List<String>team3=new ArrayList<>();
		team3.add("Kalyan");
		team3.add("Bharath");
		team3.add("Vishnu");
		team3.add("Pk");	
		
		System.out.println(team3);
		
		List<String>names=new ArrayList<>();
		names.addAll(team1);
		names.addAll(team2);
		names.addAll(1,team3);
		
		
		
		System.out.println(names);
		
		
	}

}
