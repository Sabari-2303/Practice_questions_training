package day2_programs;
import java.util.*;
public class P16_Stringfunctions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		char[] ch=str.toCharArray();
		int n=ch.length;
		int i=0,count=0;
		for(i=0;i<n;i++)
		{
			if((ch[i]=='0')||(ch[i]=='1')||(ch[i]=='2')||(ch[i]=='3')||(ch[i]=='4')||(ch[i]=='5')||(ch[i]=='6')||(ch[i]=='7')||(ch[i]=='8')||(ch[i]=='9'))
			{
				count+=1;
			}
				
		}
		if(count!=0)
		{
			System.out.println("Contain any numbers");
		}
		else
		{
			System.out.println("Does not contain any numbers");
		}
			
		

	}

}
//Another method
//String s="mystring";
//int total=s.length();
//int i;
//boolean result=false;
//char c;
//for(i=0;i<total;i++)
//{
//	c=s.charAt(i);
//	result=Character.isDigit(c);
//	if(result==true)
//	{
//		System.out.println("String contains number");
//		break;
//	}
//	else
//	{
//		if(i==total-1)
//		{
//			System.out.println("String does not contain any digits");
//		}
//	}
//}
