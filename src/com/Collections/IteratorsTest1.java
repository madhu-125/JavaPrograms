package com.Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorsTest1 {

	public static void main(String[] args) {

		List<Integer> li = new ArrayList<>();

		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);

		Iterator<Integer> itr = li.iterator();

		System.out.println(itr.next());
		System.out.println(itr.next());
		System.out.println(itr.next());
		
//		java.lang.IllegalStateException
//		itr.remove();
//		itr.remove();
//		itr.remove();
//		itr.remove();
//		itr.remove();
		
//		java.util.NoSuchElementException
		System.out.println(itr.next());
		System.out.println(itr.next());
		System.out.println(itr.next());
		System.out.println(itr.next());

	}

}
