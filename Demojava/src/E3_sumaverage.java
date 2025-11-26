import java.util.Scanner;

public class E3_sumaverage {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int x1=sc.nextInt();
		int x2=sc.nextInt();
		int x3=sc.nextInt();
		int x4=sc.nextInt();
		int x5=sc.nextInt();
		int sum=(x1+x2+x3+x4+x5);
		System.out.println("The sum is "+sum);
		int avg=sum/5;
		System.out.println("The average is "+avg);
		
		

	}

}
