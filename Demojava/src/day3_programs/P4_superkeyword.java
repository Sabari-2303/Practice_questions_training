package day3_programs;
class baseclass
{
	int x=10;
}
class subclass extends baseclass
{
	int x=100;
	void display()
	{
		System.out.println("Base class "+super.x);
		System.out.println("sub class "+x);
		
	}
}
public class P4_superkeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		subclass obj=new subclass();
		obj.display();

	}

}
