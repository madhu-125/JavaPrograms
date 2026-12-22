package com.Collections.LinkedList;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class LinkedHashMapTest3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the any string : ");
		String str = sc.nextLine();

		System.out.println(str);

		LinkedHashMap<Character, Integer> list = new LinkedHashMap<>();

		char[] ch = str.toCharArray();

		for (char c : ch) {

			if (list.containsKey(c)) {
				list.put(c, list.get(c) + 1);
			} else {
				list.put(c, 1);
			}
		}
		for (Map.Entry<Character, Integer> e : list.entrySet()) {
			System.out.println(e.getKey() + " ----> " + e.getValue());
		}
	}

}
