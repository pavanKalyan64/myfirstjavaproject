package com.javaintro;

public class Isolaton {

	Isolaton n;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize Called");
	}

	public static void main(String[] args) {
		Isolaton n1 = new Isolaton();
		Isolaton n2 = new Isolaton();

		n1.n = n2;
		n2.n = n1;
		
		n1=null;
		n2=null;
		System.gc();
	}

}
