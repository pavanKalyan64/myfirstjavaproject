package com.Stringhandling;

public class TestStrDemo2 {

	public static void main(String[] args) {
		
		String s4="Pavan";
		String s5="Java";
		String s6=s4+s5;
		System.out.println(s6);
		
		//Re Assigning
		// one object created in scp for three references
		String s1 = "Hyd";
		String s2 = "Hyd";
		String s3 = "Hyd";

		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);

		System.out.println("***After Reassining***");
		// created another object in scp withs3 reference
		s3 = "Bengalore";

		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
	}

}
