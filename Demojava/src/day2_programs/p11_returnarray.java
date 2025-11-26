package day2_programs;

public class p11_returnarray {

	public static void main(String[] args) {
		
		int no[]=new int[5];
		no[0]=10;
		no[1]=100;
		no[2]=400;
		no[3]=450;
		no[4]=500;
		int i;
		System.out.println("Initial values are");
		for(i=0;i<no.length;i++)
		{
			System.out.println(no[i]);
		}
		no=incrementByhundred(no);
		System.out.println("After incrementing to 100");
		for(i=0;i<no.length;i++)
		{
			System.out.println(no[i]);
		}
	}
	static int[] incrementByhundred(int no[])
	{
		int total=no.length;
		int i;
		for(i=0;i<total;i++)
		{
			no[i]+=100;
		}
		return(no);
	}

}
