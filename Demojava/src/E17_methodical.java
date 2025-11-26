class run
{
	void m1()
	{
		System.out.println("M1 is running");
		m2();
	}
	void m2()
	{
		System.out.println("M2 is running");
		m3();
	}
	void m3()
	{
		System.out.println("M3 is running");
	}
}
public class E17_methodical {

	public static void main(String[] args) {
		run obj=new run();
		obj.m1();
	}

}
