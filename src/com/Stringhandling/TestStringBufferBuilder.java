package com.Stringhandling;

public class TestStringBufferBuilder {

	public static void main(String[] args) {
		// String is Immutable
		// String is Not a Thread Safe
		String str = "Pavan";
		str.concat("Kalyan");
		System.out.println(str);

		// StringBuffer is Mutable
		// StringBuffer is a Thread safe
		StringBuffer sb = new StringBuffer("Prem");
		sb.append("Kumar");
		System.out.println(sb);

		// StringBuilder is mutable
		// StringBuilder is Not a Thread Safe
		StringBuilder b = new StringBuilder("Pavan");
		b.append("Kalyan");
		System.out.println(b);

	}

}
