package day2_programs;

class Sample{
	void add(int a,int b)
	{
		System.out.println(a+b);
	}
	void add(String a,String b)
	{
		System.out.println(a+b);
	}
}

public class P1_method_overloading {

	public static void main(String[] args) {
		Sample obj=new Sample();
		obj.add(5, 3);
		obj.add("I","sleep");
	}

}
