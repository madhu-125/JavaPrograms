package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class RemoveAll1 {

	public static void main(String[] args) {

		ArrayList<String> name = new ArrayList<>();

		name.add("Madhu");
		name.add("Java");
		name.add("Full");
		name.add("Stack");
		name.add("Developer");

		System.out.println(name);
		System.out.println("---------------------------");

		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		
//		java.lang.Error: Unresolved compilation problem
//		list.add(); 
		
		list.add(50);

		System.out.println(list);
		System.out.println("----------------------");

		ArrayList<Object> arr = new ArrayList<>();

		arr.addAll(name);
		arr.addAll(list);

		System.out.println(arr);
		System.out.println("----------------------");

		arr.removeAll(list);

		System.out.println(arr);

	}

}
