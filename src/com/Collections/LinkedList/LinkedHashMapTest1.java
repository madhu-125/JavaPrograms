package com.Collections.LinkedList;

import java.util.Map;
import java.util.LinkedHashMap;

public class LinkedHashMapTest1 {
	public static void main(String[] args) {

		Map<Integer, String> map = new LinkedHashMap<>();

		map.put(1, "madhu");
		map.put(5, "vishnu");
		map.put(2, "madhav");
		map.put(4, "ashok");
		map.put(3, "rakshith");

		System.out.println(map);

	}

}
