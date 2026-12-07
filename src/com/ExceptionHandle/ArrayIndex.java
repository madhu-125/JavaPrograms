package com.ExceptionHandle;

import java.util.Arrays;

public class ArrayIndex {

	public static void main(String[] args) {

		int[] arr = new int[2];

		try {
			System.out.println("in try");
			arr[2] = 4;
			System.out.println(Arrays.toString(arr));
		} catch (ArrayIndexOutOfBoundsException a) {
			System.out.println("in catch");
			System.err.println(a.toString());
		}
	}

}
