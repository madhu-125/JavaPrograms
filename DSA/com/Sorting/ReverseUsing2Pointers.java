package com.Sorting;

import java.util.Arrays;

public class ReverseUsing2Pointers {
	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
		System.out.println("Before reverse Array elements : " + Arrays.toString(arr));
		reverse(arr);
		System.out.println("After reverse Array elements : " + Arrays.toString(arr));
	}

	static void reverse(int[] arr) {

		int left = 0;
		int right = arr.length-1;
		int temp = 0;

		while (left <= right) {
			temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;

			left++;
			right--;
		}

	}

}
