package com.Collections.LinkedList;

import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class HashMapCountLetters {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the any string : ");
		String str = sc.nextLine();

		Map<Character, Integer> ham = new HashMap<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ham.containsKey(ch)) {
				ham.put(ch, ham.get(ch) + 1);
			} else {
				ham.put(ch, 1);
			}
		}

		for (Map.Entry<Character, Integer> entry : ham.entrySet()) {
			System.out.println(entry.getKey() + "---->" + entry.getValue());
		}

	}

}