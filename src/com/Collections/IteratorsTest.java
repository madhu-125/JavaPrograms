package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorsTest {
	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();

		list.add(10);
		list.add(20);
		list.add(40);
		list.add(50);

		Iterator<Integer> itr = list.iterator();

		itr.next();
		itr.remove();

		System.out.println(list);

	}

}
