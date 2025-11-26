package day3_programs;
class staticdemo
{
	int x=10;
	static int y=10;
	staticdemo()
	{
		x++;
		y++;
		System.out.println("x="+x);
		System.out.println("y="+y);
		
	}
}
public class P7_static {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new staticdemo();
		new staticdemo();
		new staticdemo();
		new staticdemo();
		

	}

}
