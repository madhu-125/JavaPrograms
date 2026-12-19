package com.Collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class ArrayListTest {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(30);
		list.add(80);
		list.add(70);
		list.add(50);

		System.out.println(list);

		Iterator<Integer> itr = list.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());   // java.util.ConcurrentModificationException
			list.add(100);
		}

		System.out.println(list);
	}

}
