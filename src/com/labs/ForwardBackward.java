package com.labs;

public class ForwardBackward {

	public static void main(String[] args) {

		int maxArea = 0;
		int maxEle = 0;

		int arr[] = { 2, 3, 1, 5, 6, 4, 8, 7 };

		for (int i = 0; i < arr.length; i++) {

			int count = 1;

			// forward
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[j] >= arr[i]) {
					count++;
				} else {
					break;
				}
			}

			// backward
			for (int k = i - 1; k >= 0; k--) {

				if (arr[k] >= arr[i]) {
					count++;
				} else {
					break;
				}
			}

			int area = count * arr[i];

			if (area > maxArea) {
				maxArea = area;
				maxEle = arr[i];
			}
		}

		System.out.println("Max Element is: " + maxEle);
		System.out.println("Max Area is: " + maxArea);
	}
}