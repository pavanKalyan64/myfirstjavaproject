package com.Stringhandling;
/*1.Find longest substring palindrome 
Input: forgeeksskeegfor
Output:geeksskeeg*/

public class TestLongestSubStringPalindrome {

	public static void main(String[] args) {
		String s = "forgeeksskeegfor";
		String long1 = "";
		for (int i = 0; i < s.length(); i++) {
			for (int j = i; j < s.length(); j++) {
				String sub = s.substring(i, j + 1);
				String rev = new StringBuilder(sub).reverse().toString();
				if (sub.equals(rev) && sub.length() > long1.length()) {
					long1 = sub;
				}

			}
		}
		System.out.println(long1);

	}

}
