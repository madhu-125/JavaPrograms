package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class RemoveAll {

	public static void main(String[] args) {

		ArrayList<Integer> arr = new ArrayList<>();
		arr.add(10);
		arr.add(20);
		arr.add(30);
		arr.add(40);
		arr.add(50);
		arr.add(60);
		System.out.println(arr);

		List<Integer> list = new ArrayList<>();
		list.add(20);
		list.add(60);
		list.add(40);
		System.out.println(list);

		arr.removeAll(list);
		System.out.println(arr);
	}

}
