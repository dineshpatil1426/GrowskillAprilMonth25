package datadriven_fm;

import java.io.FileInputStream;


import jxl.Sheet;
import jxl.Workbook;

public class ReadFile {

	public static void main(String[] args) throws Exception {
		
		// Importing input stream Class  to identify the location of excel 
		FileInputStream f = new FileInputStream("C:\\Users\\patil\\OneDrive\\Desktop\\Growskillexel.xls");
		
		// opening the excel file 
		Workbook wk = Workbook.getWorkbook(f); 
	
		// opening the sheet 
		
		Sheet s= wk.getSheet("Sheet1");
		
		/*
		 * System.out.println(s.getCell(0, 0).getContents());
		 * System.out.println(s.getCell(0, 1).getContents());
		 * 
		 * for(int i=0;i<10;i++) { System.out.println(s.getCell(0, i).getContents()); }
		 */
		 int r=s.getRows(); 
		 int c=s.getColumns();
		 
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				System.out.print(s.getCell(j,i).getContents()+" ");
			}
			System.out.println();
			
		}

	}

}
