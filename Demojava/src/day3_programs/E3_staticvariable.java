package day3_programs;
class Counter
{
	static int x=10;
	Counter()
	{
		x++;
		System.out.println(x);
	}
}

public class E3_staticvariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Counter();
		new Counter();
		new Counter();
		new Counter();
		new Counter();

	}

}
//Write a Java program to create a class called "Counter" with a static variable count.Implement a constructor that increments count every time an object is created.Print the value of count after creating several objects.
