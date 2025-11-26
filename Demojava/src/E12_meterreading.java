import java.util.Scanner;

public class E12_meterreading {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double Oldmeter=sc.nextDouble();
		double Newmeter=sc.nextDouble();
		double val=Oldmeter-Newmeter;
		if(val>1&&val<=100)
		{
			System.out.println("The charges is"+0);
		}
		else if(val>101&&val<=200)
		{
			System.out.println("The charges is"+(1*val));
		}
		else if(val>201&&val<=300)
		{
			System.out.println("The charges is"+(2*val));
		}
		else if(val>301&&val<=400)
		{
			System.out.println("The charges is"+(3*val));
		}
		else if(val>401)
		{
			System.out.println("The charges is"+(4*val+0.1*val));
		}
		
	}

}
