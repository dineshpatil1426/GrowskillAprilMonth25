package datadriven_fm;

import java.io.BufferedWriter;
import java.io.FileWriter;


public class WriteDataToNotepad {

	public static void main(String[] args) throws Exception {
		
		
		FileWriter f = new FileWriter("C:\\Users\\patil\\OneDrive\\Desktop\\output.txt");
		BufferedWriter bw= new BufferedWriter(f);
		
		bw.write("Dinesh Patil");
		bw.newLine();
		bw.write("I am QA Automation Engineer");
		bw.close();
		
		

	}

}
