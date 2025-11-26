package day2_programs;

import java.util.Arrays;

public class P14_arrayclass {

	public static void main(String[] args) {
		int no[]=new int[5];
		no[0]=1;
		no[1]=10;
		no[2]=3;
		no[3]=4;
		no[4]=6;
		System.out.println("Before sorting");
		int i=0;
		for(i=0;i<no.length;i++)
		{
			System.out.println(no[i]);
		}
		Arrays.sort(no);
		System.out.println("After sorting");
		for(i=0;i<no.length;i++)
		{
			System.out.println(no[i]);
		}
	}

}
