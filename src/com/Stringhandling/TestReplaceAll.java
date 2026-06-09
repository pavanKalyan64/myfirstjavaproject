package com.Stringhandling;

public class TestReplaceAll {

	public static void main(String[] args) {

		String str2 = "APKUH3437A";

		String St = str2.replaceAll("\\d", "X");
		System.out.println(St);

		String str3 = "Javan is Simple in vcube";
		String st = str3.replaceAll("\\s", "-");
		System.out.println(st);

		String str4 = "696393751808";
        String masked = str4.replaceAll("\\d(?=\\d{4})", "X");
		System.out.println(masked);
	}
}
