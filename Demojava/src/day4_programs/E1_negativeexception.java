package day4_programs;
import java.util.*;

public class E1_negativeexception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int i=0;
		for(i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(i=0;i<n;i++)
		{
			try
			{
				if(arr[i]>0)
				{
					System.out.println("The number is greater than zero");
				}
			}
			catch(Exception e)
			{
				System.out.println("The number is negative");
			}
		}
		

	}

}
