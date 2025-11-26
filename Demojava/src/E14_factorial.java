import java.util.*;
public class E14_factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int fact=1;
		int i=0;
		int n=sc.nextInt();
		if(n==1||n==0)
		{
			fact=1;
		}
		else
		{
		
			for(i=n;i>0;i--)
			{
				fact*=i;
			}
		}
		System.out.println(fact);

	}

}

