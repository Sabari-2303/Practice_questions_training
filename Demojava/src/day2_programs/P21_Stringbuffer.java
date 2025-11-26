package day2_programs;

public class P21_Stringbuffer {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("hi");
		System.out.println("Initial value");
		System.out.println(sb);
		System.out.println("Updated String");
		sb.append("user!");
		System.out.println(sb);
		System.out.println("Inserting new String");
		sb.insert(2, "new");
		System.out.println(sb);
		System.out.println("Replacing String");
		sb.replace(2, 6,"old");
		System.out.println(sb);
		

	}

}
