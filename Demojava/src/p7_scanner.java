import java.util.Scanner;

public class p7_scanner {

	public static void main(String[] args) 
	{
		String username;
		int age;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name");
		username=sc.next();
		System.out.println("Enter your age");
		age=sc.nextInt();
		System.out.println("Your name is "+username);
		System.out.println("Your age is "+age);
	}

}
