package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class CovertArraysToCollectionsAdd {

	public static void main(String[] args) {

		Integer[] arr = { 12, 22, 33, 44, 55, 66 };
		System.out.println("these are array elements : " + Arrays.toString(arr));

//		Here Coverting to the  Arrays To Collections
		ArrayList<Integer> arr1 = new ArrayList();
		Collections.addAll(arr1, arr);

		System.out.println("these are collection elements : " + arr1);

	}
}
