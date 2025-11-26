package day2_programs;
class Person2
{
	String name;
	int age;
	
	Person2(String s,int a)
	{
		name=s;
		age=a;
	}
	Person2(String s)
	{
		name=s;
		age=17;
	}
	void display()
	{
		System.out.println("Name"+name);
		System.out.println("Age"+age);
		
		
	}
}

public class E7_constructor {

	public static void main(String[] args) {
		Person2 obj=new Person2("Sabari");
		obj.display();
		

	}

}
//Constructor Overloading
