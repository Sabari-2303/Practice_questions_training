package day2_programs;
import java.util.*;
public class P18_noofwords {

	public static void main(String[] args) {
		String s="Apple banana cat dog";
		int tot=s.length();
		char c;
		int i=0,count=1;
		for(i=0;i<tot;i++)
		{
			c=s.charAt(i);
			if(c==' ')
			{
				count+=1;
			}
		}
		System.out.println("Total words are"+count);
	}

}
