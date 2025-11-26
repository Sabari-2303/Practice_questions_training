import java.util.*;
public class E11_stringvowelsornot {
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		char[] s=str.toCharArray();
		int n=s.length;
		int i=0,sum=0;
		for(i=0;i<n;i++)
		{
			if((s[i]=='a'||s[i]=='e'||s[i]=='i'||s[i]=='o'||s[i]=='u'||s[i]=='A'||s[i]=='E'||s[i]=='O'||s[i]=='U'))
			{				
				sum+=1;
			}
		}
		System.out.println(sum);
		sc.close();
	}

}
// String s1="Banana";
// String s2="Java";
// countvowels(s1);
// countvowels(s2);
// static void countvowels(String s)
// {
//	 char c;
//	 int tot=s.length();
//	 s=charAt(i);
// }
