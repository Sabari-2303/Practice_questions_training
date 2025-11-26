import java.util.Scanner;

public class E8_largesmall {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int[] arr=new int[5];
		for(int i=0;i<5;i++)
		{
			arr[i]=sc.nextInt();
		}
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		for(int j=0;j<5;j++)
		{
			if(arr[j]>max)
			{
				max=arr[j];
			}
			if(arr[j]<min)
			{
				min=arr[j];
			}
				
				
		}
		System.out.println("The max value is "+max);
		System.out.println("The min value is "+min);
		
//		int large,small;
//		n=sc.nextInt();
//		large=n;
//		while(n!=-999)
//		{
//			n=sc.nextInt();
//			if(n>Largest)
//			{
//				large=n;
//			}
//			if(n!=-999)
//			{
//			if(n<small)
//			{
//				small=n;
//			}
//		}
//		
//		

	}

}
