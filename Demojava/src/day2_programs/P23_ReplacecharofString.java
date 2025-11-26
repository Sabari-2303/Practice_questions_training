package day2_programs;

public class P23_ReplacecharofString {

	public static void main(String[] args) {
		String s="Apple";
		int a=3;
		char c='p';
		StringBuilder sb=new StringBuilder(s);
		sb.setCharAt(a, c);
		System.out.println(sb.toString());
		
	}

}
