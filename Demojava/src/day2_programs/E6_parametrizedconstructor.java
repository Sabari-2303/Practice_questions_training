package day2_programs;
class Man
{
	String name;
	int age;
	Man(String s,int a)
	{
		name=s;
		age=a;
	}
	void print()
	{
		System.out.println("name"+name);
		System.out.println("age"+age);
	}
}

public class E6_parametrizedconstructor {

	public static void main(String[] args) {
		Man obj=new Man("Kalai",23);
		obj.print();

	}

}
