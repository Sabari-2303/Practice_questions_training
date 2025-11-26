package day2_programs;

public class P10_arrayasarg {

	public static void main(String[] args) {
		int no[]=new int[5];
		no[0]=10;
		no[1]=22;
		no[2]=33;
		no[3]=44;
		no[4]=55;
		int greatest=findgreatest(no);
		System.out.println(greatest);

	}
	static int findgreatest(int no[])
	{
		int total=no.length,i;
		int greatest=no[0];
		for(i=1;i<total;i++)
		{
			if(no[i]>greatest)
			{
				greatest=no[i];
			}
		}
		return greatest;
	}

}
