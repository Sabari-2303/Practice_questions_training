package day3_programs;
class a
{
	int x=5;
}
class b extends a
{
	int y=10;
	void display()
	{
		System.out.println(x+y);
	}
}
class c extends a
{
	int z=15;
	void display()
	{
		System.out.println(x+z);
	}
}

public class P3_hierarchial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		b obj1=new b();
		obj1.display();
		c obj2=new c();
		obj2.display();

	}

}
