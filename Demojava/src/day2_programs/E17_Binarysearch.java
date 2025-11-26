package day2_programs;

import java.util.Scanner;

public class E17_Binarysearch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int T=sc.nextInt();
		int i=0;
		int[] arr=new int[n];
		for(i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println((binarysearch(arr,n,T)==true)?"Exist":"Not Exists");
	}
	static boolean binarysearch(int[] arr,int n,int T){
		int high=n-1;
		int low=0;
		int mid=(high+low)/2;
		while(low<=high)
		{
			if(arr[mid]==T)
			{
				return true;
			}
			else if(T<arr[mid])
			{
				high=mid-1;
			}
			else if(T>arr[mid])
			{
				low=mid+1;
			}
			
		}
		return false;
	}

}
