package day3_programs;
class base
{
	final void display()
	{
		System.out.println("Display method");
	}
}
class child extends base
{
	void display()
	{
		super.display();
		System.out.println("Sub class");
	}
}

public class P6_finalmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		base obj=new base();
		obj.display();

	}

}
