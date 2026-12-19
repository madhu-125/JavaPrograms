package com.Collections.LinkedList;

import java.util.Stack;

public class StackTest1 {
	public static void main(String[] args) {

		Stack<String> st = new Stack<>();

		st.push("Java");
		st.add("Sql");
		st.add("Html");

		st.pop();
		System.out.println(st);

	}

}
