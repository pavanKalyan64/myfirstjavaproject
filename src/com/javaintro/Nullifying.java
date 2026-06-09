package com.javaintro;

public class Nullifying {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize Called !");
	}

	public static void main(String[] args) {
		Nullifying n1 = new Nullifying();
		Nullifying n2 = new Nullifying();
		Nullifying n3 = new Nullifying();
		Nullifying n4 = new Nullifying();
//	   NULL
		
		
		n1=null;
		
		System.gc();

		System.out.println(n1);
		System.out.println(n2);
		System.out.println(n3);
		System.out.println(n4);

	}

}
