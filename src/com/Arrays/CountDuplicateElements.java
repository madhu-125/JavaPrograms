package com.Arrays;

import java.util.Arrays;

public class CountDuplicateElements {

	public static void main(String[] args) {

		int[] arr = { 9,3,5,1,9,8,7,6,7,8,9,1, 2, 1, 3, 1, 2, 3, 4, 5, 6, 1, 4, 2 };
		boolean[] status = new boolean[arr.length];
		System.out.println("before Find Array Elements :");
		System.out.println(Arrays.toString(arr));

		for (int i = 0; i < arr.length; i++) {
			if (status[i]) {
				continue;
			}
			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					status[j] = true;

				}

			}
			if (count >= 1) {
				System.out.println(arr[i] + " --- " + count);
			}
		}

	}

}
