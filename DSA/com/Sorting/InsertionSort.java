package com.Sorting;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {

		int[] arr = { 9, 4, 7, 8, 2, 1, 5, 4, 7, 8, 3 };

		int temp;
		for (int i = 1; i < arr.length; i++) {

			temp = arr[i];
			int j = i;
			while (j > 0 && arr[j - 1] > temp) {
				arr[j] = arr[j - 1];
				j -= 1;
			}
			arr[j] = temp;
		
		}	System.out.println(Arrays.toString(arr));

	}
}