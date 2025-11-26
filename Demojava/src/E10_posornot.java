import java.util.Scanner;

public class E10_posornot {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		boolean res;
		int N=sc.nextInt();
		res=checknumber(N);
		System.out.println(res);
	}
	static boolean checknumber(int x)
	{
		if(x>0)
		{
		 return true;
		}
		else
		{
		 return false;
		}
	}
	

}
