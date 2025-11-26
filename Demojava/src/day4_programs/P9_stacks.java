package day4_programs;

import java.util.Stack;

public class P9_stacks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<String> mylist=new Stack<>();
		
		System.out.println("Initial value");
		System.out.println(mylist);
		System.out.println("Size "+mylist.size());
		
		System.out.println("Adding item1");
		mylist.push("Apple");
		System.out.println(mylist);
		System.out.println("Size "+mylist.size());
		
		
		
		System.out.println("Adding item2");
		mylist.push("Banana");
		System.out.println(mylist);
		System.out.println("Size "+mylist.size());
		
		
		System.out.println("Adding item3");
		mylist.push("Grapes");
		System.out.println(mylist);
		System.out.println("Size "+mylist.size());
		
		
		
		System.out.println("Removing item");
	    mylist.pop();
		System.out.println(mylist);
		System.out.println("Size "+mylist.size());
		
		
		
		System.out.println("Removing item");
	    mylist.pop();
		System.out.println(mylist);
		System.out.println("Size "+mylist.size());
		
		
		System.out.println("Removing item");
	    mylist.pop();
		System.out.println(mylist);
		System.out.println("Size "+mylist.size());
		

	}

}
