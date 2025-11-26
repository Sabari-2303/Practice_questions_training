import java.util.*;
public class E13_pallindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		if(s==null)
		{
			System.out.println("The string is null");
		}
		String cleaned=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
		int left=0;
		int right=cleaned.length()-1;
		while(left<right)
		{
			if(cleaned.charAt(left)!=cleaned.charAt(right))
			{
				System.out.println("The string is not pallindrome");
			}
			left++;
			right--;
		}
		System.out.println("The string is pallindrome");
		

	}

}
