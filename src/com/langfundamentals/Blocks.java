package com.langfundamentals;

public class Blocks {
	static {
		System.out.println("1static block");
		Blocks b = new Blocks();

	}
	
	

	
	{
		System.out.println("1instance block ");
		
	}
	static {
		System.out.println("2static block started");

	}

	public static void main(String[] args) {
		

	}

}
