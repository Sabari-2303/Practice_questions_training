package day2_programs;

class Rectangle
{
	int length;
	int width;
	Rectangle(int l,int w)
	{
		length=l;
		width=w;
	}
	Rectangle(Rectangle r)
	{
		length=r.length;
		width=r.width;
	}
	void print()
	{
		System.out.println("The length is"+length);
		System.out.println("The width is"+width);
		
	}
}
public class E8_copycatconstructor {

	public static void main(String[] args) {
		Rectangle obj1=new Rectangle(5,6);
		obj1.print();
		Rectangle obj2=new Rectangle(obj1);
		obj2.print();

	}

}
