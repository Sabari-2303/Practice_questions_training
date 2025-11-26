package day5_programs;
class testinglifecycle extends Thread
{
	Thread t;
	String threadName;
	testinglifecycle(String tname)
	{
		threadName=tname;
		System.out.println("Thread name"+threadName+"Status : New");
	}
	public void run()
	{
		int i;
		for(i=0;i<50;i++)
		{
			System.out.println("Thread name"+threadName+"is running");
			try
			{
				Thread.sleep(2000);
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
		}
		System.out.println("Thread name"+threadName+"dead");
	}
	public void start()
	{
		t=new Thread(this,threadName);
		t.start();
	}
}

public class threadlifecycle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		testinglifecycle t1=new testinglifecycle("t1");
		testinglifecycle t2=new testinglifecycle("t2");
		t1.start();
		t2.start();

	}

}
