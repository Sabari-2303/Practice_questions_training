package day3_programs;
class c1
{
	int a=10;
}
class c2 extends c1
{
	int b=30;
}
class c3 extends c2
{
	int c=a+b;
	void display()
	{
		System.out.println(c);
	}
}

public class P2_multilevelinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		c3 obj=new c3();
		obj.display();

	}

}
