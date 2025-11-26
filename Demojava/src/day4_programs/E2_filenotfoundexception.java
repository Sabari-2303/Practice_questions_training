package day4_programs;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class E2_filenotfoundexception {

	public static void main(String[] args) throws FileNotFoundException{
		// TODO Auto-generated method stub
		FileReader file=new FileReader("c:\\file1.txt");
		BufferedReader buffer=new BufferedReader(file);


	}

}
