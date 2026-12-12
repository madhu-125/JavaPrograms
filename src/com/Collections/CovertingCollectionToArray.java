
package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;

public class CovertingCollectionToArray {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();

		al.add(10);
		al.add(30);
		al.add(50);
		al.add(60);
		al.add(90);
		al.add(40);

		System.out.println("This is Collections elements : " + al);

		System.out.println();

//		It return an array of Object[]

		Object[] arr = al.toArray();

//		Cannot invoke add(int) on the array type Object[]
//		arr.add(100);
		System.out.println("This is before adding object Array elements : " + Arrays.toString(arr));
		System.out.println();

//		After coverting collection to array add exter 1 element using Arrays.copyOf()
//		Arrays.copyOf() is a to incress the array size
		arr = Arrays.copyOf(arr, arr.length + 1);
		arr[arr.length - 1] = 100;
		System.out.println("This is after adding 1 element object  Array elements : " + Arrays.toString(arr));

//		
		Integer[] arr1 = al.toArray(new Integer[10]);
		System.out.println("This is object Array elements : " + Arrays.toString(arr));
		System.out.println();
//		Cannot invoke add(int) on the array type Integer[]
//		arr1.add(100);

		ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(101, 23, 45, 80, 98, 20));
		System.out.println("This is object Array elements : " + arr2);

//		java.lang.IndexOutOfBoundsException because first value is java tritred index value and second value is element
//		arr2.add(30,12);

		arr2.add(200);
		System.out.println(arr2);
	}

}
