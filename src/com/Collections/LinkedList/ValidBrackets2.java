package com.Collections.LinkedList;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class ValidBrackets2 {

	public static void main(String[] args) {

		Set<Integer> set = new HashSet<>();

		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		set.add(10);
		set.add(20);

		System.out.println(set);

//		Iterator<Integer> itr = set.iterator();

//		while (itr.hasNext()) {
//			System.out.println(itr.next());

//			java.util.ConcurrentModificationException
//			set.add(100);
//		}
		System.out.println(set.size());
		System.out.println(set.contains(20));

		set.remove(40);
		System.out.println(set);
	}
}