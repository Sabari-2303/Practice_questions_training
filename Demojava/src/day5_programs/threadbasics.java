package day5_programs;
class threaddemo extends Thread
{
	public void run()
	{
		System.out.println("Thread is running");
	}
}

public class threadbasics {

	public static void main(String[] args)
	{
		threaddemo obj=new threaddemo();
		obj.start();
		// TODO Auto-generated method stub

	}

}
