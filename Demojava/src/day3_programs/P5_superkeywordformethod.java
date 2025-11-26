package day3_programs;
class testing
{
	void display()
	{
		System.out.println("Base class Method");
	}
}
class sampletesting extends testing
{
	void display()
	{
		super.display();
		System.out.println("Extended class method");
	}
}

public class P5_superkeywordformethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sampletesting obj=new sampletesting();
		obj.display();

	}

}
