package com.Collections.LinkedList;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class MinPriorityQueueTest {

	public static void main(String[] args) {

//		Creates a PriorityQueue with the default initial capacity (11).
//		that orders its elements according to their natural ordering.
		Queue<Integer> q1 = new PriorityQueue<>();

		q1.offer(99);
		q1.offer(22);
		q1.offer(13);
		q1.offer(86);
		q1.offer(43);

		System.out.println(q1);
		System.out.println(q1.poll());
		System.out.println(q1.peek());

	}

}
