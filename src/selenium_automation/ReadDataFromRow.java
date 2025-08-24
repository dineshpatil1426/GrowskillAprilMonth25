package selenium_automation;

import java.io.FileInputStream;


import jxl.Sheet;
import jxl.Workbook;

public class ReadDataFromRow {

	public static void main(String[] args) throws Exception {

		// Importing input stream Class to identify the location of excel
		FileInputStream f = new FileInputStream("C:\\Users\\patil\\OneDrive\\Desktop\\Growskillexel.xls");

		// opening the excel file
		Workbook wk = Workbook.getWorkbook(f);

		// opening the sheet

		Sheet s = wk.getSheet("Sheet1");
		
		int r=s.getRows();
		
		for(int i=0;i<r;i++) {
			System.out.println(s.getCell(0, i).getContents());
		}

	}

}
