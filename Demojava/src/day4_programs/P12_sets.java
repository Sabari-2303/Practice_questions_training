package day4_programs;

import java.util.HashSet;
import java.util.Set;

public class P12_sets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String> myset=new HashSet<String>();
		myset.add("item1");
		myset.add("item2");
		myset.add("item3");
		myset.add("item4");
		myset.add("item1");
		System.out.println(myset);
		System.out.println("size"+myset.size());
		

	}

}
