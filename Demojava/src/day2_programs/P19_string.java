package day2_programs;

public class P19_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String password="Password123$";
		boolean result=false;
		int count=0;
		int i;
		char c;
		if(password.length()<8)
		{
			System.out.println("Invalid length");
		}
		else
		{
			count=password.length();
			for(i=0;i<count;i++)
			{
				c=password.charAt(i);
				if(Character.isDigit(c)==true)
				{
					result=true;
					break;
				}
				else
				{
					if(i==count-1)
					{
						result=false;
						break;
					}
				}
			}
			if(result==true)
			{
				System.out.println("Valid password");
			}
			else
			{
				System.out.println("Invalid password");
			}
		}

	}

}
