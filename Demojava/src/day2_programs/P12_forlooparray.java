package day2_programs;

public class P12_forlooparray {

	public static void main(String[] args) {
		int no[]=new int[5];
		no[0]=1;
		no[1]=5;
		no[2]=16;
		no[3]=31;
		no[4]=5;
		for(int n:no)
		{
			System.out.println("Value of no"+n);
		}

	}

}
