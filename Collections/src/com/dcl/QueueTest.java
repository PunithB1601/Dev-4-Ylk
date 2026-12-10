package com.dcl;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

public class QueueTest {

	public static void main(String[] args) {
		
		//Queue is an interface and one of the collection obj.
		PriorityQueue<String> queue=new PriorityQueue<String>();
		queue.add("Rahul");
		queue.add("Mukesh");
		queue.add("Charan");
		queue.add("Ravi");
		queue.add("Akash");
		queue.add("Akash");
		
		System.out.println(queue);
		
		System.out.println(queue.element());
		System.out.println(queue.peek());
		
		System.out.println(queue.remove());
		System.out.println(queue.poll());
		
		System.out.println("After removal - "+queue);
	}
}
