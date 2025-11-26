package day4_programs;

public class P4_multipleexceptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] n=new int[5];
		int a=5,b=5,c=5;
		try
		{
			n[10]=100;
			int d=(a/(b-c));
		}
		catch(ArithmeticException e)
		{
			System.out.println("Division by Zero Error");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array index is not correct");
		}
		finally
		{
			System.out.println("Always executed");
		}
		System.out.println("Rest of the code");

	}

}
