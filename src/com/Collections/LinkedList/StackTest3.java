package com.Collections.LinkedList;

import java.util.Stack;

public class StackTest3 {

	public static void main(String[] args) {

//		Here createing Stack and stack is empty.
		Stack<String> str = new Stack<>();

//		java.util.EmptyStackException because stack is empty nnot push any data.
//		System.out.println(str.peek());

//		java.util.EmptyStackException because stack is empty nnot push any data.
//		System.out.println(str.pop());

		str.push("Arava");
		str.push("Madhu");
		str.push("Sudhan");
		str.add("Gani");

		System.out.println(str);

		System.out.println(str.peek());

		System.out.println(str.pop());
		System.out.println(str);

		System.out.println(str.search("Madhu"));

		for (String n : str) {
			System.out.println(n);
		}

	}

}
