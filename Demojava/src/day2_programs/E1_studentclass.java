package day2_programs;
class Student
{

	int rollno;
	String studentname;
	String courseenrolled;

	void assignvalues(int r,String s,String c)
	{
		rollno=r;
		studentname=s;
		courseenrolled=c;
	}
	void printvalues()
	{
		System.out.println("Studentrollno"+rollno);
		System.out.println("Studentname"+studentname);
		System.out.println("Studentrollno"+courseenrolled);
		
	}
}

public class E1_studentclass {

	public static void main(String[] args) {
		Student obj=new Student();
		obj.assignvalues(101,"Raja","Java");
		obj.printvalues();
		
	}

}
