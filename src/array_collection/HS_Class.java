package array_collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HS_Class {

	public static void main(String[] args) {
	
		Set<String> set = new HashSet<String>();
		
		set.add("One");
		set.add("Two");
		set.add("Three");
		set.add("Four");
		set.add("Five");
		
		System.out.println(set);
		
		Iterator<String> i = set.iterator();
		
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		

	}

}
