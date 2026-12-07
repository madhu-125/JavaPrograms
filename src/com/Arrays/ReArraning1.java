package com.Arrays;

import java.util.Arrays;

public class ReArraning1 {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };

		int[] temp = new int[arr.length];
		int frist = 0;
		int last = arr.length - 1;
		int k = 0;

		System.out.println("Before ReArrange Array Elements:");
		System.out.println(Arrays.toString(arr));

		for (int i = 0; i < arr.length; i++) {

			if (i % 2 == 0) {
				temp[k++] = arr[last--];
			} else {
				temp[k++] = arr[frist++];
			}
		}
		System.out.println("After ReArraging Array Elements :");
		System.out.println(Arrays.toString(temp));
	}

}
