package day4_programs;

import java.io.File;

public class P15_fileinformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File file=new File("C:\\test.txt");
		if(file.exists())
		{
			System.out.println("Path of the file"+file.getAbsolutePath());
			System.out.println("Full name of the file"+file.getName());
			System.out.println("File can be read"+file.canRead());
			System.out.println("File can be write"+file.canWrite());
			
		}

	}

}
