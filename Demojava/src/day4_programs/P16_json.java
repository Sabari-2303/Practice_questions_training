package day4_programs;

import java.io.FileReader;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class P16_json {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JSONParser parser=new JSONParser();
		try(FileReader reader=new FileReader("c:\\testdata.json"))
		{
			//Parse the JSON File
			Object obj=parser.parse(reader);
			;
			//Cast the JSON Object (assuming the root is an object)
			JSONObject jsonObject=(JSONObject) obj;
			
			//Access data
			String name=(String) jsonObject.get("name");
			Long age=(Long)jsonObject.get("age");
			Boolean isStudent=(Boolean) jsonObject.get("isStudent");
			JSONArray courses=(JSONArray) jsonObject.get("courses");
			
			System.out.println("Name: "+name);
			System.out.println("Age: "+age);
			System.out.println("Is Student: "+isStudent);
			System.out.println("Courses:");
			for(Object course:courses)
			{
				System.out.println(" - "+course);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}
