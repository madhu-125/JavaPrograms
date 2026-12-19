package com.Collections.LinkedList;

import java.util.Stack;

public class ValidBrackets {
	public static void main(String[] args) {

		String str = "{[()]}";

		boolean valid = true;

		Stack<Character> stack = new Stack<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ch == '{' || ch == '[' || ch == '(') {

				stack.push(ch);

			} else {

				if (stack.isEmpty()) {
					valid = false;
					break;
				}
				char top = stack.pop();

				if (ch == '(' && ch == ')' || ch == '{' && ch == '}' || ch == '[' && ch == ']') {
					valid = false;
					break;

				}

			}

		}
		if (!stack.isEmpty()) {
			valid = false;
		}
		System.out.println(valid);

	}

}
