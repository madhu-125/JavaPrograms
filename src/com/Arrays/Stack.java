package com.Arrays;

public class Stack {
	public static void main(String[] args) {

		int[] arr = { 1, 9, 7, 2, 1, 0 };

		int min = 0;
		int profitmax = 0;

		for (int i = 0; i < arr.length; i++) {
		int count =i;
			for (int j = i + 1; j < arr.length; j++) {


				if (arr[i] <arr[j]) {
					profitmax=arr[j] - arr[i];
					System.out.println(profitmax + "  "+count);
				}
			}

		}
	}
}
