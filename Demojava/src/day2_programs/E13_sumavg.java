package day2_programs;

import java.util.Scanner;

public class E13_sumavg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		int i=0,sum=0;
		for(i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
	
		}
		for(i=0;i<n;i++)
		{
			sum+=arr[i];
		}
		System.out.println("Average "+sum/n);


	}

}
