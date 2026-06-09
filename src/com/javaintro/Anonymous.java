package com.javaintro;

public class Anonymous {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize Called");
	}

	public static void main(String[] args) {
		Anonymous n1 = new Anonymous();
		Anonymous n2 = new Anonymous();
		Anonymous n3 = new Anonymous();

		new Anonymous();//anonymous Object
		System.gc();

		System.out.println(n1);
		System.out.println(n2);
		System.out.println(n3);
	}

}
