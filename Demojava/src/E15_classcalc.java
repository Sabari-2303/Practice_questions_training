class calc{
	int add(int a,int b)
	{
		return a+b;
	}
	int multiply(int a,int b)
	{
		return a*b;
	}
}
public class E15_classcalc {

	public static void main(String[] args) {
		calc obj=new calc();
		System.out.println(obj.add(5, 5));
		System.out.println(obj.multiply(5, 5));
		
	}

}
