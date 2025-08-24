package datadriven_fm;

import java.io.FileInputStream;
import jxl.Sheet;
import jxl.Workbook;

public class ReadDataFromColumn {

	public static void main(String[] args) throws Exception {
		
		
		FileInputStream f= new FileInputStream("C:\\Users\\patil\\OneDrive\\Desktop\\Growskillexel.xls");		
		Workbook wk=Workbook.getWorkbook(f);
		Sheet s= wk.getSheet("Sheet1");
		
		int c=s.getColumns();
		for(int i=0;i<c;i++) {
			System.out.print(s.getCell(i, 0).getContents()+" ");
		}	
		

	}

}
