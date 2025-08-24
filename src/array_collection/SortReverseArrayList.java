package array_collection;

import java.util.ArrayList;
import java.util.Collections;

public class SortReverseArrayList {

	public static void main(String[] args) {
	
		ArrayList<Integer> l1= new ArrayList<Integer>();
		
		l1.add(103);
		l1.add(105);
		l1.add(104);
		l1.add(102);
		l1.add(101);
		
		System.out.println(l1);
		
		Collections.sort(l1);
		System.out.println(l1);
		Collections.reverse(l1);
		
		System.out.println(l1);
		
		
		
		
	}

}
