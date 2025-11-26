package day2_programs;
class demo
{
	void display()
	{
		System.out.println("Without argument");
	}
	void display(String s)
	{
		System.out.println("With string"+s);
	}
	void display(String s,int a)
	{
		System.out.println("With string and int"+s+a);
	}
	void display(int a)
	{
		System.out.println("With int"+a);
	}
}

public class E4_methodoverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demo obj=new demo();
		obj.display();
		obj.display("Sam");
		obj.display("Sam",34);
		obj.display(34);

	}

}
