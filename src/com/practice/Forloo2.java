package com.practice;

//Q) WAP to print even numbers & odd numbers using if from 0 to 100.?
public class Forloo2 {

	public static void main(String[] args) {
		for (int i = 2; i <= 10; i++) {
			if(i%2==0) {
				System.out.println(i);
			}

		}
		System.out.println("***************************");
		for (int i = 1; i <= 10; i++) {
			if(i%2==1) {
				System.out.println(i);
			}

		}
		
	}

}
