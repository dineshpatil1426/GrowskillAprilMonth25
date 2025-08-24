package array_collection;

import java.util.ArrayList;
import java.util.List;

public class Al_GenericGetSet {

	public static void main(String[] args) {
List<String> l1= new ArrayList<String>();
		
		l1.add("Dinesh");
		l1.add("Punam");
		l1.add("Aarav");
		l1.add("Raj");
		
		System.out.println(l1.get(3));
		
		l1.set(3,"patil");
		
		System.out.println(l1);
		
		
		

	}

}