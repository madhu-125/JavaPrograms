package com.Collections.LinkedList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AnagramTest {

	public static void main(String[] args) {

		String[] words = { "eat", "tea", "tan", "ate", "nat", "bat" };

		Map<String, List<String>> map = new LinkedHashMap<>();

		for (String word : words) {

			char[] ch = word.toCharArray();

			Arrays.sort(ch);

			String str = new String(ch);

			if (!map.containsKey(str)) {
				map.put(str, new ArrayList<>());
			}
			map.get(str).add(word);

		}
		System.out.println(map.values());
	}
}