package day4_programs;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class P17_filereader {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		FileReader file=new FileReader("c:\\test.txt");
		Scanner sc=new Scanner(file);
		try {
			while(Scanner.hasNext()) {
				String s=sc.nextLine();
				System.out.println(s);
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			

	}

}
