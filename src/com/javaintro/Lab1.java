package com.javaintro;

public class Lab1 {

	static int count = 0;
	{
		count = count + 1;

	}

	public static void main(String[] args) {
		Lab1 t1 = new Lab1();
		Lab1 t2 = new Lab1();
		Lab1 t56 = new Lab1();
		Lab1 t7 = new Lab1();
		
		System.out.println("main metghod started !");
		System.out.println("count of objects" + count);

	}


}
