package com.Collections.LinkedList;

import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class MaxPriorityQueueTest {

	public static void main(String[] args) {

//		Returns a comparator that imposes the reverse of the natural ordering Like DescendingOrder.
//		Queue<Integer> q2 = new PriorityQueue<>(Comparator.reverseOrder());

//		Returns a Collections
//		that imposes the reverse of the natural ordering Like DescendingOrder.
		Queue<Integer> q2 = new PriorityQueue<>(Collections.reverseOrder());
		q2.offer(99);
		q2.offer(22);
		q2.offer(13);
		q2.offer(86);
		q2.offer(43);
		System.out.println(q2);
		System.out.println(q2.poll());
	}

}
