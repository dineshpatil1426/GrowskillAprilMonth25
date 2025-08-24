package datadriven_fm;


import java.io.BufferedReader;
import java.io.FileReader;

public class ReadDataWithNotepad {

	public static void main(String[] args) throws Exception {
		
		FileReader f = new FileReader("C:\\Users\\patil\\Downloads\\Automation Testing Assignment.txt");
		BufferedReader br= new BufferedReader(f);
		
		System.out.println(br.readLine());
		

	}

}
