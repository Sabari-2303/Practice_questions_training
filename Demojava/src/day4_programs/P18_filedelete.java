package day4_programs;

import java.io.FileReader;

public class P18_filedelete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FileReader file=new FileReader("c:\\test.txt");
		if(file.delete())
		{
			System.out.println("File Deleted Successfully");
		}

	}

}
