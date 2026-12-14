package com.Collections;

import java.util.List;
import java.util.ArrayList;

public class SecondHighestValueArrayList {

	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();

		list.add(34);
		list.add(12);
		list.add(98);
		list.add(54);
		list.add(28);
		list.add(9);

		System.out.println(list);
		int max = Integer.MIN_VALUE;
		int secmax = Integer.MIN_VALUE;
		for (int num : list) {
			if (secmax < num) {
				secmax = num;
			} else if (max < secmax) {
				max = secmax;
			}

		}
		System.out.println("max value : " + max);
		System.out.println("second max : " + secmax);

	}
}
