package com.Collections.LinkedList;

import java.util.HashMap;
import java.util.Map;

public class HashMapTest1 {
	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<>();

		map.put(1, "Java");
		map.put(2, "Full");
		map.put(3, "Stack");
		map.put(4, "Deveploer");

		System.out.println(map);

		for (Map.Entry<Integer, String> name : map.entrySet()) {
			System.out.println(name.getKey() + " ---> " + name.getValue());
		}

	}

}
