package com.Collections;

import java.util.Arrays;
import java.util.List;

public class CovertArraysToCollectionsList {

	public static void main(String[] args) {

//		Type mismatch: cannot convert from List<int[]> to List<Integer>
//		int[] arr = { 10, 20, 30, 40, 50, 60 };
		Integer[] arr = { 10, 20, 30, 40, 50, 60 };

		System.out.println("this are Array elements : " + Arrays.toString(arr));

//		Here Covert Arrays To CollectionsList
//		it is not support add and remove , but only  we can update 
		List<Integer> arr1 = Arrays.asList(arr);

		arr1.set(1, 100);
		System.out.println(arr1);
	}

}
