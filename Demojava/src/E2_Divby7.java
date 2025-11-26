import java.util.Scanner;

public class E2_Divby7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		if(num%7==0)
		{
			System.out.println("The given number is Divisible by 7");
			
		}
		else
		{
			System.out.println("The given number is not Divisible by 7");
		}
		

	}

}
