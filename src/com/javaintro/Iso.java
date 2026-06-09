package com.javaintro;

public class Iso {
	Iso s;
	protected void finalize() {
		System.out.println("Delete");
	}
	Iso(){
		System.out.println("Const");
	}

	public static void main(String[] args) {
		Iso s1=new Iso();
		Iso s2=new Iso();
		new Iso();
		
		
		s1.s=s2;
		s2.s=s1;
		s1=null;
		s2=null;
		System.gc();

	}

}
