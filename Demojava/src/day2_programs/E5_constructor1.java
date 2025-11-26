package day2_programs;
class Person
{
	String name;
	int age;
	Person()
	{
		name="Raja";
		age=10;
		System.out.println("The constructor works here");
	}
	void print()
	{
		System.out.println("name "+name);
		System.out.println("age "+age);
		
	}
}

public class E5_constructor1 {

	public static void main(String[] args) {
		Person obj=new Person();
		obj.print();

	}

}
