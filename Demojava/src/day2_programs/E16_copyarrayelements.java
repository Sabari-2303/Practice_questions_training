package day2_programs;

public class E16_copyarrayelements {

	public static void main(String[] args) {
		int nos[]=new int[5];
		nos[0]=1;
		nos[1]=2;
		nos[2]=3;
		nos[3]=4;
		nos[4]=5;
		int copy[]=new int[5];
		copy[0]=nos[0];
		copy[1]=nos[1];
		copy[2]=nos[2];
		copy[3]=nos[3];
		copy[4]=nos[4];
		int i=0;
		System.out.println("After copying");
		for(i=0;i<copy.length;i++)
		{
			System.out.println(copy[i]);
		}

	}

}
