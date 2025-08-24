package array_collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionPro1 {

	public static void main(String[] args) {
		
		
		List<String> ylist= new ArrayList<String>();
		
		ylist.add("1998-Spiderman-Tomhanson");
		ylist.add("2001-avengers-Bradd");
		ylist.add("1995-fastnfurious-angelina");
		
		
		Collections.sort(ylist);
		
		System.out.println(ylist);
		
		
		
		

	}

}
