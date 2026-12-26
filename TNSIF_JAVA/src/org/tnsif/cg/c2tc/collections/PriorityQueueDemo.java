package org.tnsif.cg.c2tc.collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		
		Queue<Integer> qq= new PriorityQueue<>();
		
		qq.offer(2);
		qq.offer(15);
		qq.offer(3);
		
		System.out.println("collectin is:" +qq);
		
		System.out.println(qq.poll());
		System.out.println(qq);
		
		System.out.println(qq.peek());
		System.out.println(qq);
		
		System.out.println(qq.poll());
		System.out.println(qq);
		
		System.out.println(qq.poll());
		System.out.println(qq);
		
		System.out.println();
		
		
		// TODO Auto-generated method stub

	}

}
