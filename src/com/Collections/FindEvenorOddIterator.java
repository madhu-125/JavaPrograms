package com.Collections;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class FindEvenorOddIterator {

	public static void main(String[] args) {

		List<Integer> arr = new ArrayList<>();

		arr.add(12);
		arr.add(20);
		arr.add(11);
		arr.add(13);
		arr.add(15);
		arr.add(22);
		arr.add(67);
		arr.add(24);
		arr.add(24);

		System.out.println(arr);

		Iterator<Integer> itr = arr.iterator();
		int count = 0;
		int count1 = 0;
		while (itr.hasNext()) {
			int a = itr.next();
			if (a % 2 == 0) {
				count++;

			} else {
				count1++;
			}

		}
		System.out.println("Even values are count : " + count);
		System.out.println("odd values are count : " + count1);

	}

}
