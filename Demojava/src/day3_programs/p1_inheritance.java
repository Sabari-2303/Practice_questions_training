package day3_programs;
class one
{
	int a=10;
}
class two extends one
{
	int b=10;
	void add()
	{
		System.out.println(a+b);
	}
}
public class p1_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		two obj=new two();
		obj.add();

	}

}
