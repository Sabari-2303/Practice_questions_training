package day2_programs;

public class P22_strinbuilderops {

	public static void main(String[] args) {
		String s1="Sam";
		String s2="Came";
		StringBuffer sb=new StringBuffer(s1);
		sb=sb.append(s2);
		System.out.println(sb.toString());
//		if(s1.equals(s2))
//		{
//			System.out.println("same");
//		}

	}

}
