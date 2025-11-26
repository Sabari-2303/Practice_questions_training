package Day_3_programs;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import jxl.CellType;

public class P2_apachepoi {


	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		try(FileInputStream file=new FileInputStream("D:\\document.xlsx");
				HSSFWorkbook workbook=new HSSFWorkbook(file))
         {
        	 HSSFSheet sheet=workbook.getSheetAt(0);
        	 Iterator<Row> rowIterator=sheet.iterator();
        	 while(rowIterator.hasNext())
        	 {
        		 Row row=rowIterator.next();
        		 Iterator<org.apache.poi.ss.usermodel.Cell> celliterator=row.cellIterator();
        		 while(celliterator.hasNext())
        		 {
        			 org.apache.poi.ss.usermodel.Cell cell=celliterator.next();
        			 switch(cell.getCellType())
        			 {
        			 case STRING:
        				 System.out.println(cell.getStringCellValue()+"\t");
        				 break;
        			 case NUMERIC:
        				 System.out.println(cell.getNumericCellValue()+"\t");
        				 break;
        			default:
        				break;
        			 }
        		 }
        		 System.out.println();
        	 }
	
         }
        catch(IOException e)

		{
			e.printStackTrace();
		}

	}

}
