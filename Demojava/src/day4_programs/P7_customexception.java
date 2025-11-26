package day4_programs;

public class P7_customexception {

	public static void main(String[] args) throws myexception {
		// TODO Auto-generated method stub
		int a=-10;
		try
		{
		if(a<0)
		{
			throw new myexception("A can't be negative");
		}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
        System.out.println("Rest of the code");
	}

}
