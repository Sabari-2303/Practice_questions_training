package day2_programs;

public class E2_separateclass {
	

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


