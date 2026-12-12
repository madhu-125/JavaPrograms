package com.Arrays;

import java.util.Arrays;

public class AddElementAfterExecute {

	public static void main(String[] args) {

		Integer[] arr = { 12, 2, 2, 33, 44, 55, 66, 88 };

		System.out.println(Arrays.toString(arr));

//		after fixed the array size  add exter 1 element using Arrays.copyOf()
//		Arrays.copyOf() is a to incress the array size

		arr = Arrays.copyOf(arr, arr.length + 3);
		arr[arr.length - 2] = 100;
		arr[arr.length - 1] = 200;

		System.out.println(Arrays.toString(arr));
	}

}
