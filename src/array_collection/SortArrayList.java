package array_collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortArrayList {

	public static void main(String[] args) {
		 
		List<String> list1= new ArrayList<String>();
		
		list1.add("Mango");
		list1.add("Apple");
		list1.add("Banana");
		list1.add("Grapes");
		
		//Sorting the List
		
		Collections.sort(list1);
		
		for(String fruits : list1) {
			System.out.println(fruits);
		}

	}

}
