package com.Collections.LinkedList;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Iterator;
import java.util.List;

public class CopyOnWriteArrayListTest {

	public static void main(String[] args) {

		List<Integer> list = new CopyOnWriteArrayList<>();

		list.add(20);
		list.add(40);
		list.add(30);
		list.add(10);
		list.add(80);
		list.add(90);

		System.out.println(list);

		Iterator<Integer> itr = list.iterator();

//		while (itr.hasNext()) {
//			System.out.println(itr.next());
//			list.add(100);
//		}

		for (int n : list) {
			System.out.println(n);
			list.add(100);
		}

//		for (int i = 0; i < list.size(); i++) {
//			System.out.println(list.get(i));
//			list.add(100);
//		}
		System.out.println(list);
	}

}
