package com.Arrays;

import java.util.Arrays;

public class ReArraning {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };

		int[] temp = new int[arr.length];

		int last = arr.length - 1;
		int frist = 0;
		int k = 0;
		System.out.println("Before Rearrange Array elements : ");
		System.out.println(Arrays.toString(arr));

		while (frist <= last) {
			temp[k++] = arr[last--];

			if (frist <= last) {
				temp[k++] = arr[frist++];
			}
		}
		System.out.println("After Rearrange Array elements : ");
		System.out.println(Arrays.toString(temp));
	}

}
