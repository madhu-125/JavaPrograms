package com.Collections.LinkedList;

import java.util.Map;
import java.util.HashMap;

public class FindDuplicateElement {

	public static void main(String[] args) {

		int[] value = { 2, 2, 2, 3, 4, 5, 6, 5, 7, 8, 9, 0, 3, 2, 8, 5, 6, 7, 8, 5 };

		Map<Integer, Integer> has = new HashMap<>();

		for (int i = 0; i < value.length; i++) {

			if (has.containsKey(value[i])) {

				has.put(value[i], has.get(value[i]) + 1);
			} else {
				has.put(value[i], 1);
			}

		}
		System.out.println(has);
	}

}
