package com.arrays;

import java.util.Scanner;

public class MagicNumberorDigitsum {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int n=sc.nextInt();
		
		while(n>9) {
			int sum=0;
			
			while(n!=0) {
				int r=n%10;
				n=n/10;
				sum=sum+r;
			}
			n=sum;
		}
		if(n==1) {
			System.out.println("Magic no");
		}else {
			System.out.println("not");
		}
	}

}
