package day4_programs;
import java.util.*;

public class p1_exceptionhandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		try
		{
			System.out.println("Enter the first number");
			a=sc.nextInt();
			System.out.println("Enter the Second number");
			b=sc.nextInt();
			c=a+b;
			System.out.println("The result is "+c);
		}
		catch(Exception e)
		{
			System.out.println("Error in the input");
		}
		System.out.println("Rest of the code");

	}

}
