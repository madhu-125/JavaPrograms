package com.Collections;

import java.util.Arrays;
import java.util.ArrayList;

public class CovertArraysToCollectionsArrayList {

	public static void main(String[] args) {

//		Here Array
		Integer[] arr = { 12, 23, 34, 45, 56, 67 };

		System.out.println("These are Array elements : " + Arrays.toString(arr));
		System.out.println();

//		Here covertind Arrays to collection
		ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(arr));
		System.out.println("Before add These are List elements : " + arr1);
		System.out.println();

//		Here add the elements
		arr1.add(100);
		arr1.add(500);
		System.out.println("After added These elements : " + arr1);
		System.err.println();

//		Here remove the elements
		arr1.remove(3);
		System.out.println("After Remove elements : " + arr1);

	}
}
