package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FindMissingValuesPredefined {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();

		list.add(1);
		list.add(3);
		list.add(5);
		list.add(7);

		int min = Collections.min(list);
		int max = Collections.max(list);

		System.out.println(min);
		System.out.println(max);
		// System.out.println(list.size());
		System.out.println("This is for each :");
		for (int i = min; i < max; i++) {
			if (!list.contains(i))
				System.out.println(i);
		}

		int max1 = Integer.MIN_VALUE;
		int min1 = Integer.MAX_VALUE;

		for (int l : list) {
			if (l < min1) {
				min1 = l;
			} else if (l > max1) {
				max1 = l;
			}
		}

		System.out.println("This is for loop :");
		for (int i = min1; i <= max1; i++) {
			if (!list.contains(i)) {
				System.out.println(i);
			}
		}

	}
}
