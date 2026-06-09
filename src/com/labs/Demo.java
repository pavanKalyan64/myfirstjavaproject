package com.labs;



public class Demo {

	static int r =3;
	String S="pavan";
	static {
		System.out.println(r);
	}
	{
		Demo d1 =new Demo();
		System.out.println(S);
	}
	public static void main(String[] args) {
		Demo d=new Demo();

	}

}
