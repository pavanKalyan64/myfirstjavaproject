package com.Stringhandling;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
		System.out.println("Main Method Started!");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter first String");//"listen"
		String str = sc.next();

		System.out.println("Enter Second String");//"silent"
		String str1 = sc.next();

		char[] name = str.toCharArray();
		char[] name1 = str1.toCharArray();

		Arrays.sort(name);
		Arrays.sort(name1);

		boolean status = Arrays.equals(name, name1);

		if (name==name1) {
			System.out.println("Given Strings are Anagram");
		}else {
			System.out.println("not");
		}

	}

}
