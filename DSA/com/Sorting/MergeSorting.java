package com.Sorting;

import java.util.Arrays;

public class MergeSorting {

	public static void main(String[] args) {

		int[] arr = { 12, 1, 3, 4, 65, 34, 76, 99, 12, 4 };

		System.out.println("Before Sorting : " + Arrays.toString(arr));

		display(arr);
		System.out.println("After Sorting : " + Arrays.toString(arr));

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
			right[j] = arr[i++];
		}

		display(left);
		System.out.println(Arrays.toString(left));

		display(right);
		System.out.println(Arrays.toString(right));

		merge(left, right, arr);

	}

	static void merge(int[] l, int[] r, int[] arr) {
		int i = 0;
		int j = 0;
		int k = 0;
		while (i < l.length && j < r.length) {
			if (l[i] < r[j]) {
				arr[k++] = l[i++];
			} else {
				arr[k++] = r[j++];
			}
		}
		while (i < l.length) {
			arr[k++] = l[i++];
		}
		while (j < r.length) {
			arr[k++] = r[j++];
		}
	}
}