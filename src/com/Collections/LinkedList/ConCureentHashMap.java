package com.Collections.LinkedList;

import java.util.concurrent.ConcurrentHashMap;

public class ConCureentHashMap {
	public static void main(String[] args) {

		ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

		map.put(1, "Madhu");
		map.put(2, "Ashok");
		map.put(3, "yashwanth");
		map.put(4, "Naveen");
		map.put(5, "Rakshith");

		System.out.println(map);

		map.put(1, "Madhu sudhan");

		System.out.println(map);
		map.remove(2);
		System.out.println(map);

	}

}
