
package com.exam;

/*Write a Java program to rearrange the elements of an integer array based on the following conditions:

Identify the middle element of the array.

All elements before the middle index must be arranged in descending order.

All elements after the middle index must be arranged in ascending order.

The middle element should remain unchanged.

Do not use any built-in sorting methods.*/

//inputint[] arr = {5, 3, 9, 1, 8, 2, 7};
public class Week21Q6 {

	public static void main(String[] args) {
		int arr[] = { 5, 3, 9, 1, 8, 2, 7 };
		int n = arr.length;

		int mid = n / 2;

		// All elements before the middle index must be arranged in descending order.
		for (int i = 0; i < mid-1; i++) {
			int temp = 0;

			for (int j = i + 1; j < mid; j++) {

				if (arr[j] > arr[i]) {

					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}
			}
		}

		// All elements after the middle index must be arranged in ascending order.

		for (int i = mid+1; i <n-1; i++) {

			int temp = 0;

			for (int j = i+1; j <n; j++) {

				if (arr[i] > arr[j]) {

					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}

			}

		}
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}

	}
}
