package module_7;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

public class stack_queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Stack<String> a = new Stack<>();
//		a.push("lion");
//		a.push("monkey");
//		a.push("tiger");
//		System.out.println(a);
//		
//		a.pop();
//		System.out.println(a);
//		System.out.println(a.peek());
		
//		Queue<Integer> q = new LinkedList<>();
//		q.offer(12);
//		q.offer(34);
//		q.offer(36);
//		
//		System.out.println(q);
//		System.out.println(q.poll());
//		System.out.println(q);
//		
//		System.out.println(q.peek());
		
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.offer(40);
		pq.offer(12);
		pq.offer(24);
		pq.offer(36);
		
		System.out.println(pq); //min heap
		pq.poll();
		System.out.println(pq);
		System.out.println(pq.peek());
		
		PriorityQueue<Integer> pqs = new PriorityQueue<>(Comparator.reverseOrder());
		pqs.offer(40);
		pqs.offer(12);
		pqs.offer(24);
		pqs.offer(36);
		
		System.out.println(pqs); //max heap
		pqs.poll();
		System.out.println(pqs);
		System.out.println(pqs.peek());
		
		ArrayDeque<Integer> ad = new ArrayDeque<>();
		ad.offer(23);
		ad.offerFirst(12);
		ad.offerLast(45);
		ad.offer(26);
		
		System.out.println(ad);
		System.out.println(ad.peekFirst());
		System.out.println(ad.peekLast());
		System.out.println(ad.pollFirst());
		System.out.println(ad.pollLast());
	}

}
