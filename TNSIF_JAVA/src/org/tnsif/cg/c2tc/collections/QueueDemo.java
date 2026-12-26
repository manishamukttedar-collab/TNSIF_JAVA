package org.tnsif.cg.c2tc.collections;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

	public static void main(String[] args) {
		
		Queue<Integer> queue = new LinkedList<>();
		queue.add(10);
		queue.add(20);
		queue.add(30);
		System.out.println("Collecetion is :" +queue);
		
		System.out.println("Front element using the peek is :" + queue.peek());
		System.out.println("Remove and return the front element is:" +queue.poll());
		
		System.out.println("new Front element using the peek is :" + queue.peek());
		
		System.out.println("Remove and return the rest element is:" +queue.poll());
		System.out.println("Remove rest of the element is:" +queue.poll());
		
		System.out.println(queue.isEmpty());
		
		
	
	}

}
