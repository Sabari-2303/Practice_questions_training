package day4_programs;

import java.io.FileWriter;

public class P16_filewriter {

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		FileWriter file=new FileWriter("C:\\test.txt");
		file.write("Raja");
		file.read("College");

	}

}
