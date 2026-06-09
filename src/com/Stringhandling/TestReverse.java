package com.Stringhandling;

/*Reverse the words in a sentence (not characters).
✅ Example
Input: "I love Java"
Output: "Java love I"*/
public class TestReverse {

	public static void main(String[] args) {
		String inp = "I love Java";
		String[] arr = inp.split(" ");

		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}

	}

}
