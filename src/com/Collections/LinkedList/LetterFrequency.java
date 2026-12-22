package com.Collections.LinkedList;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

public class LetterFrequency {

	public static void main(String[] args) {

		String name = "hi hello how are you doing today hi hello ";

		String[] word = name.split(" ");

		System.out.println(Arrays.toString(word));
		Map<String, Integer> has = new HashMap<>();

		for (int i = 0; i < word.length; i++) {
			if (has.containsKey(word[i])) {
				has.put(word[i], has.get(word[i]) + 1);
			} else {
				has.put(word[i], 1);
			}
		}
		System.out.println(has);
	}

}

// 7 2 5 2 1 2 3 4 5 
// 15

//
