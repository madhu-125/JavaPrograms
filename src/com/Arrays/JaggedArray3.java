package com.Arrays;

public class JaggedArray3 {

	public static void main(String[] args) {

		int[][] arr = new int[2][];

//		arr[0] = new int[] { 93, 2, 1, 4, 2, 4, 5, 6, 5, 6 };
		arr[1] = new int[] { 3, 2, 1, 4, 2, 4, 5, 6, 5, 6 };
		arr[0] = new int[] { 13, 12, 11, 14, 15, 16 };
//		arr[0] = new int[] { 83, 2, 1, 4, 2, 4, 5, 6, 5, 6 };

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println(" ");
		}
	}

}
