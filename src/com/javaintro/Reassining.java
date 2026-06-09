package com.javaintro;

public class Reassining {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize Called !");
	}

	public static void main(String[] args) {
		Reassining n1 = new Reassining();
		Reassining n2 = new Reassining();
		Reassining n3 = new Reassining();
		Reassining n4 = new Reassining();
//	   Reassining
	
      
		n1=n3;

		System.gc();
		
		System.out.println(n1);
		System.out.println(n2);
		System.out.println(n3);
		System.out.println(n4);
//		System.gc();
	}

}