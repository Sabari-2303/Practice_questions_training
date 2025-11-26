class Sample{
	int x=10;
	void m1()
	{
		System.out.println(x);
	}
	void m2()
	{
		System.out.println("The man is running");
	}
}
public class p15_class {

	public static void main(String[] args) {
		Sample obj=new Sample();
		obj.x=100;
		obj.m1();
		obj.m2();
		
		
		

	}

}
//Similarly you can mention the variable or function without an object in the same class
//for eg
//class dog
//{
//	void m1()
//	{
//		System.out.println("I am angry");
//		m2();
//	}
//	void m2()
//	{
//		int x=10;
//		System.out.println(x);
//	}
//}
//public class p15_class {
//
//	public static void main(String[] args) {
//		dog obj=new dog();
//		
//		obj.m1();
//		
//		
//		
//
//	}
//
//}
//Similarly the methods can return values also for eg
//class dog
//		{
//	       int x=3;
//			void m1()
//			{
//				System.out.println("I am angry");
//				int a=m2(int x);
//				System.out.println(a);
//			}
//			int m2(int num)
//			{
//			 int k=num+10;
//			 return k;
//			}
//		}
//public class p15_class {
//
//	public static void main(String[] args) {
//		dog obj=new dog();
//		
//		obj.m1();
//		
//		
//		
//
//	}
//
//}
//
