package day2_programs;
import java.util.*;
public class E15_userinputarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("Enter the ArrayLimit ="+n);
		int i=0;
		int[] arr=new int[n];
		for(i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		for(i=0;i<n;i++)
		{
			System.out.println("Element of a"+"["+i+"]"+"="+arr[i]);
		}
		System.out.println("Display array elements");
		for(i=0;i<n;i++)
		{
			System.out.println(arr[i]);
		}
		
	    

	}

}
