package com.Arrays;

import java.util.Arrays;

public class ArraayTest {

	public static void main(String[] args) {
		int[][] arr = { { 12, 3, 4, }, { 3, 4, 5, }, { 32, 54, 76, } };

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
			
				System.out.print( arr[i][j]  + "  ");
				System.out.println("|");
			}
			System.out.println("  ");
		}
	}

}
