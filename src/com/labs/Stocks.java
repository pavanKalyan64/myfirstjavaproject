package com.labs;

public class Stocks {

	public static void main(String[] args) {
		int arr[] = { 10, 9, 1, 2, 27, 3, 7 };
		int profit = 0;
		int maxprofit = 0;
		int min = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
			profit = arr[i] - min;
			if (profit > maxprofit) {
				maxprofit = profit;
			}

		}
		System.out.println(min + " " +maxprofit);
	}

}
