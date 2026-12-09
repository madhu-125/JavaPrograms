package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Vector;
import java.util.Stack;

public class ListTypes {
	public static void main(String[] args) {

//		ArrayList example
		ArrayList<String> boys = new ArrayList<>();

		boys.add("madhu");
		boys.add("vishnu");
		boys.add("madhav");
		boys.add("yashwanth");

		System.out.println(boys);
		System.out.println();
		for (String n : boys) {
			System.out.println(n);
		}

//		Collections example
		Collection<String> girls = new ArrayList<>();

		girls.add("rani");
		girls.add("sujatha");
		girls.add("Suvrana");
		girls.add("suguna");
		System.out.println();
		System.out.println(girls);

		System.out.println();
		for (String s : girls) {
			System.out.println(s);
		}

//		List example
		List<String> students = new ArrayList<>();

		students.addAll(boys);
		students.addAll(girls);

		System.out.println();
		System.out.println(students);
		System.out.println();

//		using for each loop because values print individually like without [] brackets.
		for (String stud : students) {
			System.out.println(stud);
		}

		boys.clear();
		System.out.println(boys);

		System.out.println(students.equals(girls));

//		hashcode generate
		System.out.println(boys.hashCode());
		System.out.println(girls.hashCode());

//		Vector example
		Vector<String> v = new Vector<>();
		v.add("Arava");
		v.add("Madhu");
		v.add("Sudhan");

		System.out.println(v);

//		Stack example
		Stack<Integer> s = new Stack<>();

		s.add(12);
		s.add(05);
		s.add(2003);

		System.out.println(s);

		List<Object> details = new ArrayList<>();

		details.addAll(v);
		details.addAll(s);

		System.out.println(details);
	}

	
}
