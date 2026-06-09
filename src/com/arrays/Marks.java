package com.arrays;

public class Marks {

	public static void main(String[] args) {
		int[] marks= {54,55,60,80,90,70};
		
		double Totalmarks=0;
		double Avgmarks=0;
		
		for(int i=0;i<marks.length-1;i++) {
			Totalmarks=Totalmarks+marks[i];
			
		}
		Avgmarks=Totalmarks/marks.length;
		System.out.println("Total Marks is: "+Totalmarks);
		System.out.println("Average Marks is: "+Avgmarks );
		
	}

	
}
