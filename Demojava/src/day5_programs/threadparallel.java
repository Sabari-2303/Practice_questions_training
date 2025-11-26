package day5_programs;
class runparallel extends Thread
{
	Thread t;
	String threadname;
	
	runparallel(String tname)
	{
		threadname=tname;
		System.out.println("Thread name"+threadname+"Started.....");
	}
	public void run()
	{
		int i;
		for(i=0;i<=50;i++)
		{
			System.out.println("Thread name"+threadname);
			try
			{
			 Thread.sleep(2000);
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
		}
	}
	public void start()
	{
		t=new Thread(this,threadname);
		t.start();
	}
}

public class threadparallel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		runparallel t1=new runparallel("P1");
		runparallel t2=new runparallel("P2");
		t1.start();
		t2.start();
		

	}

}
