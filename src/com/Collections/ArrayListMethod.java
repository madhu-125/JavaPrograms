package com.Collections;

import java.util.ArrayList;

public class ArrayListMethod {

	public static void main(String[] args) {

		ArrayList<String> arr = new ArrayList<>();

		arr.add("madhu");
		arr.add("vishnu");
		arr.add("madhav");
		arr.add("madhusudhan");

		System.out.println(arr);

		System.out.println(arr.get(1));

		arr.set(3, "kiran");
		System.out.println(arr);

		arr.remove(3);
		System.out.println(arr);

	}

}
