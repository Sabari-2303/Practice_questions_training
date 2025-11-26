package day3_programs;
class program1
{
	program1()
	{
		System.out.println("Program1");
	}
}
class program2 extends program1
{
	program2()
	{
		System.out.println("Program2");
	}
}
class program3 extends program2
{
	program3()
	{
		System.out.println("Program3");
	}
}

public class P8_multilevelinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new program3();

	}

}
//Program 3 will call all the program methods
