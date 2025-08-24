package datadriven_fm;

import java.io.FileInputStream;
import jxl.Sheet;
import jxl.Workbook;

public class ReadDataRowAndColumn {

	public static void main(String[] args) throws Exception {
		
		
		FileInputStream f= new FileInputStream("C:\\Users\\patil\\OneDrive\\Desktop\\Growskillexel.xls");		
		Workbook wk=Workbook.getWorkbook(f);
		Sheet s= wk.getSheet("Sheet1");
		
		int rw=s.getRows();
		int cm=s.getColumns();
		for(int i=0;i<rw;i++) {
			for(int j=0;j<cm;j++) {
			System.out.print(s.getCell(j,i).getContents()+"  ");
			}
			System.out.println();
		}

	}

}
