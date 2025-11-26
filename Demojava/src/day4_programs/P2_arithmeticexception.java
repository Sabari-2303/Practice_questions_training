package day4_programs;

public class P2_arithmeticexception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
		int a=10,b=5,c=0;
		int d=((a-b)/c);
		System.out.println(d);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Division by Zero error");
		}
		System.out.println("Rest of the code");

	}

}
