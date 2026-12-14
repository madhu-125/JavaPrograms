package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class FindHighestValueArrayList {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();

		list.add(15);
		list.add(10);
		list.add(67);
		list.add(30);
		list.add(27);
		list.add(101);
		System.out.println(list);

		int max = Integer.MIN_VALUE;
		for (int n : list) {

			if (max < n) {
				max = n;
			}

		}
		System.out.println("the maximum value : " + max);

	}
}
