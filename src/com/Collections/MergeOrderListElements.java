package com.Collections;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class MergeOrderListElements {

	public static void main(String[] args) {

		List<Integer> list1 = new ArrayList<>();

		list1.add(1);
		list1.add(3);
		list1.add(5);

		System.out.println(list1);

		List<Integer> list2 = new ArrayList<>();

		list2.add(2);
		list2.add(4);
		list2.add(6);
		System.out.println(list2);

		List<Integer> merge = new ArrayList<>();

		merge.addAll(list1);
		merge.addAll(list2);
//		System.out.println("merged values : " + merge);

//		Collections.sort(merge);
//		System.out.println(merge);

		System.out.println("Before sorting: " + merge);

//	    Sorting without Collections.sort()
		for (int i = 0; i < merge.size(); i++) {

			for (int j = i + 1; j < merge.size(); j++) {

				if (merge.get(i) > merge.get(j)) {

					int temp = merge.get(i);

					merge.set(i, merge.get(j));

					merge.set(j, temp);
				}
			}
		}

		System.out.println("After sorting: " + merge);
	}

}
