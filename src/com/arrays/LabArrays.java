package com.arrays;

import java.util.Scanner;

public class LabArrays {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size");
		int n =sc.nextInt();
		
		int[] arr=new int[n];
		
		System.out.println("Enter Your  values for your Arry");
		for(int i=0;i<n;i++) {
			
			arr[i]=sc.nextInt();
			
		}
		System.out.println("********************************");
		
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);
		}
		
	}
}
