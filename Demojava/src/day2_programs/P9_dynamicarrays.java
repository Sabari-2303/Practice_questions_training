package day2_programs;
import java.util.*;
public class P9_dynamicarrays {

	public static void main(String[] args) {
		int total;
		System.out.println("Enter the number of values");
		Scanner sc=new Scanner(System.in);
		total=sc.nextInt();
		int nos[]=new int[total];
		int i;
		for(i=0;i<total;i++)
		{
			System.out.println("Enter the value");
			nos[i]=sc.nextInt();
		}
		for(i=0;i<total;i++)
		{
			System.out.println("Values of nos["+i+"]=>"+nos[i]);
		}
	}

}
