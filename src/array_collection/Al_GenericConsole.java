package array_collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Al_GenericConsole {

	public static void main(String[] args) {
		
		List<String> l = new ArrayList<String>();
		
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the name :");
		
		for(int i=0;i<4;i++) {
			String val=s.nextLine();
			l.add(val);
		}
		System.out.println(l);

	}

}
