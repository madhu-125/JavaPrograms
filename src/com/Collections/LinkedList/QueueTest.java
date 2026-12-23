package com.Collections.LinkedList;

import java.util.LinkedList;
import java.util.Queue;

public class QueueTest {

	public static void main(String[] args) {

		Queue<Integer> q1 = new LinkedList<>();

		q1.offer(99);
		q1.offer(22);
		q1.offer(13);
		q1.offer(86);
		q1.offer(43);

		System.out.println(q1);
		System.out.println(q1.poll());
		System.out.println(q1.peek());
System.out.println("----------------------------------");
		Queue<Integer> q = new LinkedList<>();

		q.add(20);
		q.add(30);
		q.add(11);
		q.add(2);
		q.add(99);

//		queue is empty below methods call throws the java.util.NoSuchElementException
		System.out.println(q);
		System.out.println(q.remove());
		System.out.println(q.element());
		System.out.println(q);
		q.add(100);
		System.out.println(q);
	}
}
