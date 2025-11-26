package day4_programs;
 
import java.io.File;
import java.io.IOException;

public class P14_file {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File myfile=new File("C:\\test.txt");
		boolean res=myfile.createNewFile();
		if(res==true)
		{
			System.out.println("File does not exists...New file got created");
		}
		else
		{
			System.out.println("File already exists...New file not created");
		}

	}

}
