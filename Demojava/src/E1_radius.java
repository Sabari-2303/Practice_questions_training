import java.util.Scanner;

public class E1_radius {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius");
		float radius=sc.nextFloat();
		double area=(3.14*radius*radius);
		System.out.println("The area of the circle is= "+area);
		
		

	}

}
