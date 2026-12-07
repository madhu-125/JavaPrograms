package com.Arrays;

public class JaggedArray2 {
	public static void main(String[] args) {

		int[][] arr = { { 1, 8, 9, 9, 1 }, { 1, 3, 4, 5, 5, 7 }, { 1, 6, 6, 7, 8, 9, 1 }, { 1, 2, 2, 2, 4, 5, 5, 7 },
				{ 4, 5, 8, 5, 6, 8, 1, 2, 1 }, { 1, 4, 5, 3, 4, 5, 5, 7 }, { 2, 8, 5, 8, 1, 2, 1 },
				{ 1, 2, 4, 5, 5, 7 }, { 1, 8, 9, 9, 1 } };

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(" " + arr[i][j] + " ");
			}
			System.out.println(" ");
		}
	}
}
