class Stringunity
{
	int Stringlength(String a)
	{
		return a.length();
	}
	int countvowels(String a)
	{
		int count=0;
		char[] ch=a.toCharArray();
		for(int i=0;i<a.length();i++)
		{
			if((ch[i]=='a')||(ch[i]=='e')||(ch[i]=='i')||(ch[i]=='o')||(ch[i]=='u'))
			{
				count+=1;
			}
			
		}
		return count;
	}
}
public class E16_Stringunity {

	public static void main(String[] args) {
		Stringunity obj=new Stringunity();
		System.out.println(obj.Stringlength("java"));
		System.out.println(obj.countvowels("apple"));
	}

}
