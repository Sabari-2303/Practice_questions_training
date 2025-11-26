package day3_programs;
class Shape
{
	
	void getperimeter()
	{
		System.out.println("The perimeter is");
	}
	void getArea()
	{
		System.out.println("The area is");
	}
}
class Circle extends Shape
{
	double r;
	void getperimeter(double r)
	{
		super.getperimeter();
		System.out.println(2*3.14*r);
	}
	void getArea(double r)
	{
		super.getArea();
		System.out.println(3.14*r*r);
	}
}

public class E2_shapeoveride {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle obj=new Circle();
		obj.getperimeter(3);
		obj.getArea(5);

	}

}
