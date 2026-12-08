package com.Collections;

import java.util.Collection;
import java.util.ArrayList;

public class Tset1 {

	public static void main(String[] args) {

		Collection<Object> c = new ArrayList<>();

		c.add(10);
		c.add("Madhu");
		c.add(12f);
		c.add(123d);
		c.add('A');
		c.add(true);
		c.add(12345678888888888L);
		c.add(false);
		c.add(null);
//		c.add()
		System.out.println(c);

		Collection<String> c1 = new ArrayList<>();
		c1.add("Madhu");
		c1.add("Vishnu");
		c1.add("Madhav");
		c1.add("Java full stack");
		System.out.println(c1);

		Collection<Integer> c2 = new ArrayList<>();
		c2.add(7681);
		c2.add(7995);
		c2.add(7971);
		System.out.println(c2);

		Collection<Character> c3 = new ArrayList<>();
		c3.add('B');
		c3.add('C');
		System.out.println(c3);
	}

}
