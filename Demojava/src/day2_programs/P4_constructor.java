
package day2_programs;
class student
{
	int rollno;
	String sname;
	String course;
	
	student()
	{
		rollno=1;
		sname="user1";
		course="bca";
		System.out.println("Constructor is working here");
	}
	void print()
	{
		System.out.println("Rollno"+rollno);
		System.out.println("Name"+sname);
		System.out.println("Course"+course);
	}
}

public class P4_constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		student obj=new student();
		obj.print();

	}

}
