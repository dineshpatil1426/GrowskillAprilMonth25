package datadriven_fm;


import java.io.FileOutputStream;
import jxl.Workbook;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

public class WriteDataFromExcel {

	public static void main(String[] args) throws Exception {
		
		FileOutputStream f = new FileOutputStream("C:\\Users\\patil\\OneDrive\\Desktop\\WriteExcelSheet.xls");
		
		WritableWorkbook wk = Workbook.createWorkbook(f);
		WritableSheet ws= wk.createSheet("Calculate1", 1);
		
		int a=10;
		int b=200;
		int c=a*b;
		int d=a+b;
		int e=b/a;
		
		Label l =new Label(0, 1, "total c is :"+c);
		Label l1 =new Label(0, 2, "total d is :"+d);
		Label l2 =new Label(0, 3, "total e is :"+e);
		
		ws.addCell(l);
		ws.addCell(l1);
		ws.addCell(l2);
		
		wk.write();
		wk.close();

	}

}
