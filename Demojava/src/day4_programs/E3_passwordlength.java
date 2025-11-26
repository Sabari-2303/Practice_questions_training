package day4_programs;
import java.util.*;

public class E3_passwordlength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s="Raja";
		int len=s.length();
		try
		{
			if(len>8)
			{
				System.out.println("The Password has 8 Characters");
			}
		}
		catch(Exception e)
		{
			System.out.println("Error! Password length is below 8");
		}

	}

}
