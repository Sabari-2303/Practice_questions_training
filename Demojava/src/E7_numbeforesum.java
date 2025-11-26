import java.util.Scanner;

public class E7_numbeforesum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int N=sc.nextInt();
		
		int i=0,sum=0,avg=0,count=1;
		while(N!=-999)
		{
			sum+=N;
			count++;
			N=sc.nextInt();
		}
		
		avg=sum/count;
		System.out.println("Total values entered"+count);
		System.out.println(sum);
		System.out.println(avg);
		
		

	}

}
