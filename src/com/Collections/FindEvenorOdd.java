package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class FindEvenorOdd {

	public static void main(String[] args) {

		int[] arr = { 12, 13, 24, 241, 55, 33, 56, 6, 4, 8 };

		List<Integer> list = new ArrayList<>(Arrays.asList(12, 13, 24, 241, 55, 33, 56, 6, 4, 8));

		Iterator<Integer> itr = list.iterator();
		int count = 0;
		int count1 = 0;
		for (Integer li : list) {
			System.out.println(li);

			if (li % 2 == 0) {
				count++;
			} else {
				count1++;

			}
		}
		System.out.println("Even value Count number : " + count);
		System.out.println("Odd value Count number : " + count1);

	}
}
