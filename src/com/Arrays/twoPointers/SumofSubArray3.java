package com.Arrays.twoPointers;

public class SumofSubArray3 {
	public static void main(String[] args) {

		int[] arr = { 5, -1, 5, 7, 9, 8 };
		int k = 0;
		int i;
		for (i = 0; i < arr.length; i++) {
			int sum = 0;
			for (int j = 0; j < 3; j++) {
				sum += arr[(i + j) % arr.length];

			}
//			System.out.println(sum);
			if (k < sum) {
				k = sum;
			}

		}
		System.out.println("The maxsum of sub : " + k + " ----> Index value : " + i);
	}
}