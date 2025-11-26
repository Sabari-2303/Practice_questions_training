package day4_programs;

import java.util.PriorityQueue;

public class P10_Queues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> myqueue=new PriorityQueue<>();
		System.out.println("Initial list");
		System.out.println(myqueue);
		
		System.out.println("Adding new item");
		myqueue.add("java");
		System.out.println("size"+myqueue.size());
		System.out.println(myqueue);
		
		System.out.println("Adding new item");
		myqueue.add("C++");
		System.out.println("size"+myqueue.size());
		System.out.println(myqueue);
		
		System.out.println("Adding new item");
		myqueue.add("C#");
		System.out.println("size"+myqueue.size());
		System.out.println(myqueue);
		
		System.out.println("First element"+myqueue.peek());
		System.out.println(myqueue.poll());
		
		myqueue.clear();
		
		System.out.println("After removing all items,First element"+myqueue.peek());
	}

}
