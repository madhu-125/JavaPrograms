package com.Sorting;

import java.util.Arrays;

public class MergeSorting1 {

	public static void main(String[] args) {

		int[] arr = { 9, 64, 7, 48, 48, 23, 7, 47, 3, 7 };

		display(arr);
		System.out.println(Arrays.toString(arr));
	}

	static void display(int[] arr) {

		if (arr.length == 1) {
			return;
		}

		int[] left = new int[arr.length / 2];
		int[] right = new int[arr.length - left.length];

		int i;

		for (i = 0; i < left.length; i++) {
			left[i] = arr[i];
		}
		for (int j = 0; j < right.length; j++) {
			right[j] = arr[j];
		}

		display(left);
		System.out.println(Arrays.toString(left));

		display(right);
		System.out.println(Arrays.toString(right));
	}

}
