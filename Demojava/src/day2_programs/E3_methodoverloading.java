package day2_programs;
class Tree
{
	void Add(int a,int b)
	{
		System.out.println(a+b);
	}
	void Add(String a,String b)
	{
		System.out.println(a+b);
	}
}

public class E3_methodoverloading {

	public static void main(String[] args) {
		Tree obj=new Tree();
		obj.Add(2, 5);
		obj.Add("Dumb","place");

	}

}
