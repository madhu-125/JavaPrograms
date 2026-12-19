package com.Collections.LinkedList;

import java.util.List;
import java.util.Stack;

public class StackTest2 {

	public static void main(String[] args) {

//		here Onbject is UpCatsting 
		List<String> str = new Stack<>();

//		Unresolved compilation problem: The method push(String) is undefined for the type List<String>.
//		because here i'm created upcasting object it consider like List.
//		str.push("Madhu");

		str.add("Madhu");
		str.add("Arava");
		str.add("Sudhan");
		str.add("Gani");

		System.out.println(str);
		
		System.out.println();
	}

}
