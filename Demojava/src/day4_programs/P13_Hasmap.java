package day4_programs;

import java.util.HashMap;

public class P13_Hasmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String> employee=new HashMap<Integer,String>();
		employee.put(1,"user1");
		employee.put(2,"user2");
		employee.put(3,"user3");
		employee.put(4,"user4");
		System.out.println("List of employees"+employee);
		System.out.println("After removing employee");
		employee.remove(3);
		System.out.println("List of employees"+employee);
		

	}

}
